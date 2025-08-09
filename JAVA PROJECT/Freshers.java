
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


 */
public class Freshers extends javax.swing.JFrame {

    
    public Freshers() {
        initComponents();
        try {
           
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
            int c=0;
            
            String query = "SELECT * FROM manager";
            PreparedStatement statement = connection.prepareStatement(query);
            java.sql.ResultSet resultSet = statement.executeQuery();
            DefaultTableModel tableModel = new DefaultTableModel();
            tableModel.addColumn("Name");
            tableModel.addColumn("Number");
            tableModel.addColumn("Mail");
            tableModel.addColumn("Password");
            tableModel.addColumn("Status");
            tableModel.addColumn("Click");
            
            String id="";
            while (resultSet.next()) {
                
                id = resultSet.getString("Name");
                String name = resultSet.getString("Mail");
                String dest=resultSet.getString("Password");
                String req=resultSet.getString("Number");
                
                String status=resultSet.getString("Status");
                if(status.equals("pending")){
                    ((DefaultTableModel) tableModel).addRow(new Object[]{id, req,name,dest,status});               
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
                    String phone = jTable1.getValueAt(selectedRow, 1).toString();
                    
                    updateRequestToAccepted(phone);
                    
                    
                    ((DefaultTableModel) jTable1.getModel()).fireTableDataChanged();
                }
            }
        });
    }

   private void updateRequestToAccepted(String phoneNo) {
    try {
        
        System.out.println(phoneNo);
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
       
        String updateQuery = "UPDATE manager SET `Status` = 'accepted' , ID = ? WHERE Number = ? ";
        PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
        
        String id = null;

        try {
            Connection connection1 = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
            String query = "SELECT * FROM manager";
            PreparedStatement statement = connection1.prepareStatement(query);
            java.sql.ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                
                id = resultSet.getString("ID");
            }
            if (id == null || id.equals("NULL")) {
                id = "12345";
            }
            int n = Integer.parseInt(id);
            n = ((n * 3) / 5);
            if (n < 1000) {
                n = n * 9;
            }
            String Number = phoneNo;
            System.out.println(Number);
            String ID = String.valueOf(n);
            System.out.println(ID);
            updateStatement.setString(1, ID);
            updateStatement.setString(2, Number);
            
            int rowsAffected = updateStatement.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Accepted");
            } else {
                JOptionPane.showMessageDialog(null, "No rows updated. Check the vehicle and try again.");
            }

            
            updateStatement.close();
            connection1.close();
        } catch (SQLException e) {
            System.out.println(e + "dcssdd");
        }

    } catch (SQLException ex) {
        ex.printStackTrace();
        System.out.println(ex + "saxajsxjn");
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
            java.util.logging.Logger.getLogger(Freshers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Freshers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Freshers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Freshers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Freshers().setVisible(true);
            }
        });
    }

   
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    
}
