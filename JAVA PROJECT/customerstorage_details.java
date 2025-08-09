
package customerstoragedetails;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javaapplication.CustomerAccess;
import javaapplication.HomePage;
import javaapplication.Name;


public class customerstorage_details extends javax.swing.JFrame {

   
    public customerstorage_details() {
        initComponents();
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
            int c=0;
            String query = "SELECT * FROM product where Customer = ? ";
            PreparedStatement statement = connection.prepareStatement(query);
            String cust=Name.getName();
            statement.setString(1,cust);
            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()) {
                
                String name = resultSet.getString("Name");
                
                String date = resultSet.getString("Date");
                String customer = resultSet.getString("Customer");
                try {
                    Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
                    String sql = "SELECT * FROM customer WHERE Name = ?";
                    PreparedStatement pst = connect.prepareStatement(sql);
                    pst.setString(1, cust);
                    ResultSet rs=pst.executeQuery();
                    if(rs.next()){
                        String status=rs.getString("Status");
                        if(status.equals("pending")){
                            jLabel14.setText(status);
                        }
                        else
                            jLabel16.setText(status);
                    }
                    rs.close();
                    connect.close();
                }
                catch(SQLException e){
                System.out.println(e+"dcssdd");
                }
                int rent = resultSet.getInt("Rent");
                String rentAmt=String.valueOf(rent);
                int advance=rent%10;
                String advanceAmt=String.valueOf(advance);
                int recipt=0;
                String sql="SELECT * FROM product WHERE Customer = ?";
                try{
                    Connection connect1 = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
                    PreparedStatement statement1 = connect1.prepareStatement(sql);
                    statement1.setString(1, cust);
                    java.sql.ResultSet rs = statement1.executeQuery();
                    if(rs.next()){
                        recipt=rs.getInt("Name");
                    }
                    rs.close();
                    connect1.close();
                }
                 catch (SQLException ex) {
                 ex.printStackTrace();
                }
                String reciptNo=String.valueOf(recipt);
                jLabel7.setText(reciptNo);
                jLabel12.setText(cust);
                jLabel8.setText(name);
                jLabel9.setText(date);
                jLabel10.setText(rentAmt);
                jLabel11.setText(advanceAmt);
            }
            resultSet.close();
            statement.close();
            connection.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    
    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();

        
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        
        

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        new HomePage().setVisible(true);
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
            java.util.logging.Logger.getLogger(customerstorage_details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(customerstorage_details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(customerstorage_details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(customerstorage_details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new customerstorage_details().setVisible(true);
            }
        });
    }

   
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
   
}
