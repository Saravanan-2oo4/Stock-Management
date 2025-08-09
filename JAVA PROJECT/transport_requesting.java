
package javaapplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class transport_requesting extends javax.swing.JFrame {

   
    public transport_requesting() {
        initComponents();
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
            int c=0;
            String query = "SELECT * FROM transport";
            PreparedStatement statement = connection.prepareStatement(query);
            java.sql.ResultSet resultSet = statement.executeQuery();

            DefaultTableModel tableModel = new DefaultTableModel();
            tableModel.addColumn("Vehicle");
            tableModel.addColumn("Transport type");
            tableModel.addColumn("Rent");
            tableModel.addColumn("Destination");
            tableModel.addColumn("Request");
            tableModel.addColumn("Customer name");
            tableModel.addColumn("Packing Date");
            tableModel.addColumn("Delivery date");
             
            while (resultSet.next()) {
                String id = resultSet.getString("vehicle");
                String name = resultSet.getString("transportType");
                double age = resultSet.getDouble("Rent");
                String dest = resultSet.getString("Destination");
                String req = resultSet.getString("Request");
                String cust = resultSet.getString("Customer");
                String pack = resultSet.getString("PackingDate");
                String delivary = resultSet.getString("delivaryDate");
                if(req.equals("accepted")){
                    tableModel.addRow(new Object[]{id, name, age, dest, req, cust, pack, delivary});
                }
               
            }

            jTable1.setModel(tableModel);
            jTable1.getColumnModel().getColumn(2).setPreferredWidth(40);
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
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();

       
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
        

    private void formWindowClosed(java.awt.event.WindowEvent evt) {
        new ManagerAccess().setVisible(true);
        this.dispose();
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        new transport_requesting().setVisible(true);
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
            java.util.logging.Logger.getLogger(transport_requesting.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(transport_requesting.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(transport_requesting.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(transport_requesting.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new transport_requesting().setVisible(true);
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
