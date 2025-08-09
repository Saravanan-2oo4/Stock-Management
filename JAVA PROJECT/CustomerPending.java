
package javaapplication;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;


public class CustomerPending extends javax.swing.JFrame {

    
    public CustomerPending() {
        initComponents();
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
            int c=0;
            String query = "SELECT * FROM customer";
            PreparedStatement statement = connection.prepareStatement(query);
            java.sql.ResultSet resultSet = statement.executeQuery();
            String sql="SELECT * FROM product WHERE Customer = ?";
            DefaultTableModel tableModel = new DefaultTableModel();
            tableModel.addColumn("NAME");
            tableModel.addColumn("Mail ID");
            tableModel.addColumn("Phone number");
            tableModel.addColumn("Product name");
            tableModel.addColumn("Address");
            tableModel.addColumn("Rent");
            tableModel.addColumn("Status");
            while (resultSet.next()) {
                String id = resultSet.getString("Name");
                String name = resultSet.getString("Mail");
                double age = resultSet.getDouble("Rent");
                String dest = resultSet.getString("Phone");
                String req = resultSet.getString("Status");
                String cust = resultSet.getString("Address");
                String product = null;
                try{
                    Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
                    PreparedStatement statement1 = connect.prepareStatement(sql);
                    statement1.setString(1, id);
                    java.sql.ResultSet rs = statement1.executeQuery();
                    if(rs.next()){
                        product=rs.getString("Name");
                    }
                    rs.close();
                    connect.close();
                }
                 catch (SQLException ex) {
                 ex.printStackTrace();
                }
                if(req.equals("pending")){
                    tableModel.addRow(new Object[]{id, name, dest, product, cust, age, req});
                }
               
            }

            jTable1.setModel(tableModel);
            int buttonColumnIndex = ((DefaultTableModel) tableModel).getColumnCount();
            jTable1.getColumnModel().getColumn(buttonColumnIndex - 1).setCellRenderer(new ButtonRenderer());
            jTable1.getColumnModel().getColumn(buttonColumnIndex - 1).setCellEditor(new ButtonEditor(new JTextField()));

            
            resultSet.close();
            statement.close();
            connection.close();                                 
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    
    }
    static class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            setText("Accept request");
            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {
    protected JButton button;
    private String label;
    private boolean isPushed;

    public ButtonEditor(JTextField textField) {
        super(textField);
        button = new JButton();
        button.setOpaque(true);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fireEditingStopped();

                
                int selectedRow = jTable1.getSelectedRow();
                if (selectedRow != -1) {
                    String name = jTable1.getValueAt(selectedRow, 0).toString();
                    updateRequestToAccepted(name);
                    
                   
                    ((DefaultTableModel) jTable1.getModel()).fireTableDataChanged();
                }
            }
        });
    }

    private void updateRequestToAccepted(String cust) {
    try {
        
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
        int id=0,receipt=0;
        try {
            Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
            String query = "SELECT * FROM customer";
            PreparedStatement statement = connect.prepareStatement(query);
            java.sql.ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
               
                id = resultSet.getInt("Receipt");
            }
            receipt=((id*4)/7);
            if(receipt<1000){
                receipt=receipt*2;
            }
            } 
        catch (SQLException ex) {
            ex.printStackTrace();
        }
        
        String updateQuery = "UPDATE customer SET Status = ? , Receipt =? WHERE Customer = ? ";
        PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
        
        updateStatement.setString(1,"accepted");
        updateStatement.setInt(2,receipt);
        updateStatement.setString(3,cust);
        int rowsAffected = updateStatement.executeUpdate();

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(null, "SHIPPING WILL START SOON");
        } else {
            JOptionPane.showMessageDialog(null, "No rows updated. Check the vehicle and try again.");
        }

        
        updateStatement.close();
        connection.close();
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
}

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        if (isSelected) {
            button.setForeground(table.getSelectionForeground());
            button.setBackground(table.getSelectionBackground());
        } else {
            button.setForeground(table.getForeground());
            button.setBackground(table.getBackground());
        }

        label = (value == null) ? "" : value.toString();
        button.setText(label);
        isPushed = true;
        return button;
    }

    @Override
    public Object getCellEditorValue() {
        if (isPushed) {
            JOptionPane.showMessageDialog(null, "the stock will start shipping in few minutes");
        }
        isPushed = false;
        return label;
    }
    @Override
    public boolean stopCellEditing() {
        isPushed = false;
        return super.stopCellEditing();
    }
}

    
    @SuppressWarnings("unchecked")
   
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();

        
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        new CustomerPending().setVisible(true);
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
            java.util.logging.Logger.getLogger(CustomerPending.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CustomerPending.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CustomerPending.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CustomerPending.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CustomerPending().setVisible(true);
            }
        });
    }

    
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    
