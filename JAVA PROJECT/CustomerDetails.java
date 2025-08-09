
package javaapplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;


public class CustomerDetails extends javax.swing.JFrame {

    
    public CustomerDetails() {
        initComponents();
        try {
            
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
            int c=0;
            
            String query = "SELECT * FROM customer";
            PreparedStatement statement = connection.prepareStatement(query);
            java.sql.ResultSet resultSet = statement.executeQuery();
            TableModel tableModel = new DefaultTableModel();
            ((DefaultTableModel) tableModel).addColumn("Name");
            ((DefaultTableModel) tableModel).addColumn("Mail");
            ((DefaultTableModel) tableModel).addColumn("Address");
            ((DefaultTableModel) tableModel).addColumn("Phone");
            ((DefaultTableModel) tableModel).addColumn("Receipt");
            ((DefaultTableModel) tableModel).addColumn("Rent");
            ((DefaultTableModel) tableModel).addColumn("Status");
            String id="";
            while (resultSet.next()) {
                
                id = resultSet.getString("Name");
                String name = resultSet.getString("Mail");
                String dest=resultSet.getString("Address");
                String req=resultSet.getString("Phone");
                String cust=resultSet.getString("Receipt");
                String rent=resultSet.getString("Rent");
                String status=resultSet.getString("Status");
                ((DefaultTableModel) tableModel).addRow(new Object[]{id, name,dest,req,cust,rent,status});
            }
            System.out.println(id);
            
            
            jTable1.setModel(tableModel);
            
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
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

         
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
       new CustomerDetails().setVisible(true);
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
            java.util.logging.Logger.getLogger(CustomerDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CustomerDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CustomerDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CustomerDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CustomerDetails().setVisible(true);
            }
        });
    }

    
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    
}
