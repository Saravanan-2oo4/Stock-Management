
package productdetails.java;

import customerstoragedetails.customerstorage_details;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;
import javaapplication.CustomerAccess;
import javaapplication.Name;
import java.time.LocalDate;
import java.time.chrono.Chronology;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Locale;
import javax.swing.JOptionPane;


public class ProductDetails extends javax.swing.JFrame {

    
    public ProductDetails() {
        initComponents();
        
    }

   
    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });

        
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

       
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {
    }
    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {
    }
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String quant=jTextField2.getText();
        String Category=(String) jComboBox1.getSelectedItem();
        String expiry=jTextField3.getText();
        float quantity=Float.parseFloat(quant);
        String name=jTextField4.getText();
        String cust="geee";
        PRODUCT p=new PRODUCT(Category, name, expiry, quantity);
        p.calDay();
        int rent=p.calRent();
        System.out.println(rent);
        try{
            
            String sql="INSERT INTO `product`(`Category`, `Name`, `Quantity`, `Date`, `Customer`, `Rent`, `Receipt`) VALUES (?,?,?,?,?,?,?)";
            Connection connect=DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL","root","");
            PreparedStatement pst;
            pst = connect.prepareStatement(sql);
            pst.setString(1,Category);
            pst.setString(2,name);
            pst.setFloat(3,quantity);
            pst.setString(4,expiry);
            pst.setString(5, cust);
            pst.setInt(6, rent);
            pst.setString(7, "NULL");
            try {
                    Connection connect1 = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
                    String updateQuery = "UPDATE customer SET Rent = ? WHERE CustomerName = ? "; // Change 'Customer' to the correct column name
                    PreparedStatement update = connect1.prepareStatement(updateQuery);
                    update.setInt(1, rent);
                    update.setString(2, cust); // Use 'cust' instead of 'name' if that's the correct variable
                    int rowsAffected = update.executeUpdate();

                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(null, "SHIPPING WILL START SOON");
                    } else {    
                        JOptionPane.showMessageDialog(null, "No rows updated. Check the variable and try again.");
                    }

                    update.close();
                    connect1.close();
                    } catch (SQLException ex) {
                            ex.printStackTrace();
                    }
            pst.executeUpdate();
        }
        
        catch(SQLException e){
            System.out.println(e+"CScsc");
        }
        new customerstorage_details().setVisible(true);
        this.dispose();
    }
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        new ProductDetails().setVisible(true);
        this.dispose();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ProductDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ProductDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ProductDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ProductDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ProductDetails().setVisible(true);
                
            }
        });
    }

   
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    
}
class PRODUCT {
    String category,name,storageTime;
    float quantity;
    int noOfDays;
    Scanner in=new Scanner(System.in);
    PRODUCT(){
        category="";
        name="";
        storageTime="";
        quantity=0;
    }
    PRODUCT(String categoryString,String name,String expiry,float quantity){
        category=categoryString;
        this.name=name;
       storageTime=expiry;
        this.quantity=quantity;
    }
    
    int calRent(){
        int rent=0;
        System.out.println(noOfDays);
        for(int i=1;i<=noOfDays;i++){
            rent+=i+500;
           
        }
        
        return rent;
    }
    void calDay(){
    
        String pattern = "dd-MM-yyyy";
        String dateString1;
            dateString1 = storageTime;

        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String currentFormattedDate = currentDate.format(formatter);
        String dateString2 = currentFormattedDate;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Date date1 = sdf.parse(dateString1);
            Date date2 = sdf.parse(dateString2);
            LocalDate localDate1 = date1.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            LocalDate localDate2 = date2.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            long daysDifference = ChronoUnit.DAYS.between(localDate2, localDate1);
            noOfDays = (int) daysDifference;
           
        } catch (ParseException e) {
            e.printStackTrace();
        }
        
    } 
}
