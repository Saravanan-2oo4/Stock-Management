
package javaapplication;
import java.sql.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class SignPage extends javax.swing.JFrame {

    
    public SignPage() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
   
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField9 = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPasswordField2 = new javax.swing.JPasswordField();
        jLabel7 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String name=jTextField1.getText();
        String number=jTextField4.getText();
        String mail=jTextField9.getText();
        //String Id=jTextField6.getText();
        char[] pssword=jPasswordField1.getPassword();
        String password=new String(pssword);
        char[] repss=jPasswordField2.getPassword();
        String repass=new String(repss);
        System.out.println("Password: " + password);
        System.out.println("Re-entered Password: " + repass);
        if(password.equals(repass)){
            try{
                
                String sql="INSERT INTO `Manager`(`Name`, `Number`, `Mail`, `Password`, `Status`) VALUES (?,?,?,?,?)";
                Connection connect=DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL","root","");
                PreparedStatement pst;
                pst = connect.prepareStatement(sql);
                pst.setString(1,name);
                pst.setString(2,number);
                pst.setString(4,password);
                pst.setString(3,mail);
                pst.setString(5,"pending");
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Wait for the admin to accept your request", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
                new HomePage().setVisible(true);
                dispose();
            }
            
            catch(SQLException e){
                System.out.println(e);
            }
        }
        else{
            jLabel7.setText(" Password incorrect");
        }
        
        }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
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
            java.util.logging.Logger.getLogger(SignPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SignPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SignPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SignPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SignPage().setVisible(true);
            }
        });
    }

    
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField9;
   
}
