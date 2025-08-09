
package javaapplication;

import customerstoragedetails.customerstorage_details;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class CustomerAccess extends javax.swing.JFrame {

    
    public CustomerAccess() {
        initComponents();
        String name = Name.getName();
       
        jLabel3.setText(name);
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String currentFormattedDate = currentDate.format(formatter);
        String selectQuery = "SELECT delivaryDate,Customer FROM transport";
        String deleteQuery = "DELETE FROM transport WHERE delivaryDate = ?";
        String deleteQuery1 = "DELETE FROM customer WHERE Name = ?";
        String deleteQuery2 = "DELETE FROM product WHERE Customer = ?";
        try (
                
                Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
                
                
                PreparedStatement selectStatement = connection.prepareStatement(selectQuery);
                
                
                ResultSet resultSet = selectStatement.executeQuery();
                ) {
            
            while (resultSet.next()) {
                String pack = resultSet.getString("delivaryDate");
                String custName = resultSet.getString("Customer");
                
                if(pack != null){
                if (pack.equals(currentFormattedDate)) {
                    
                    try (
                           
                            PreparedStatement deleteStatement = connection.prepareStatement(deleteQuery)
                            ){
                        try (
                                
                                PreparedStatement deleteStatement1 = connection.prepareStatement(deleteQuery1)
                                )
                        {
                            try (
                                    
                                    PreparedStatement deleteStatement2 = connection.prepareStatement(deleteQuery2)
                                    ){
                                
                                deleteStatement.setString(1, pack);
                                deleteStatement1.setString(1, custName);
                                deleteStatement2.setString(1, custName);
                                int rowsAffected = deleteStatement.executeUpdate();
                                int rowsAffected1 = deleteStatement1.executeUpdate();
                                int rowsAffected2 = deleteStatement2.executeUpdate();
                            } catch (SQLException e) {
                                e.printStackTrace();
                            }
                        }
                        catch (SQLException e) {
                            e.printStackTrace();
                        }
                    }
                    catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        
    }

    
    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();

        
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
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

        
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        
            

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        Name.clear();
        new CustomerLogin().setVisible(true);
        this.dispose();
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        int ch=0;
        try{
                String sql="SELECT * FROM transport";
                Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL","root","");
                PreparedStatement pst = connection.prepareStatement(sql);
                java.sql.ResultSet rs=pst.executeQuery();
                while(rs.next()){
                    ch=ch+1;
                    System.out.println(ch);
                }
                if(ch>5){
                    JOptionPane.showMessageDialog(this, "TRANSPORTATION IS NOT POSSIBLE \n TRY AGAIN AFTER SOME TIME", "SORRY😥😔😞", JOptionPane.ERROR_MESSAGE);
                }
                else{
                    new TransportDetails().setVisible(true);
                    this.dispose();
                }
            }
            
            catch(SQLException e){
                System.out.println(e);
            }
        
    }

    private void formWindowClosed(java.awt.event.WindowEvent evt) {
        Name.clear();
        new HomePage().setVisible(true);
        this.dispose();
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        new customerstorage_details().setVisible(true);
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
            java.util.logging.Logger.getLogger(CustomerAccess.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CustomerAccess.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CustomerAccess.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CustomerAccess.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CustomerAccess().setVisible(true);
            }
        });
    }

   
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
  
}
