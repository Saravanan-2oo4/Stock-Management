
package javaapplication;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.TableCellRenderer;

public class display_details extends javax.swing.JFrame {

    
    public display_details() {
        initComponents();
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
            int c=0;
            String query = "SELECT * FROM transport";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            DefaultTableModel tableModel = new DefaultTableModel();
            tableModel.addColumn("Vehicle");
            tableModel.addColumn("Transport type");
            tableModel.addColumn("Rent");
            tableModel.addColumn("Destination");
            tableModel.addColumn("Request");
            tableModel.addColumn("Customer name");
            
            tableModel.addColumn("Distance");
            tableModel.addColumn("Requests");
            while (resultSet.next()) {
                String id = resultSet.getString("vehicle");
                String name = resultSet.getString("transportType");
                double age = resultSet.getDouble("Rent");
                String dest = resultSet.getString("Destination");
                String req = resultSet.getString("Request");
                String cust = resultSet.getString("Customer");
                String dist = resultSet.getString("Distance");
                
                if(req.equals("pending")){
                    tableModel.addRow(new Object[]{id, name, age, dest, req, cust,dist,"click"});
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
                    String vehicle = jTable1.getValueAt(selectedRow, 0).toString();
                    String transport = jTable1.getValueAt(selectedRow, 1).toString();
                    String dest = jTable1.getValueAt(selectedRow, 3).toString();
                    String cust = jTable1.getValueAt(selectedRow,5).toString();
                    String dist = jTable1.getValueAt(selectedRow, 6).toString();
                    int distance=Integer.parseInt(dist);
                    updateRequestToAccepted(vehicle,transport,distance,cust,dest);
                    
                    
                    ((DefaultTableModel) jTable1.getModel()).fireTableDataChanged();
                }
            }
        });
    }

    private void updateRequestToAccepted(String vehicle,String transport,int dist,String Customer,String destination) {
    try {
        
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "");
        TransportClass t = new TransportClass(transport, vehicle, dist, destination);
        t.findDate();
        String pack=t.packDate();
        String delivary=t.deliveryDate();
       
        String updateQuery = "UPDATE transport SET request = ? , PackingDate = ? , delivaryDate = ? WHERE Customer = ? ";
        PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
        
        updateStatement.setString(1,"accepted");
        updateStatement.setString(2,pack);
        updateStatement.setString(3,delivary);
        updateStatement.setString(4,Customer);
        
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
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });
       
        
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        new display_details().setVisible(true);
        this.dispose();
    }

    private void formWindowClosed(java.awt.event.WindowEvent evt) {
        new ManagerAccess().setVisible(true);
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
            java.util.logging.Logger.getLogger(display_details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(display_details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(display_details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(display_details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new display_details().setVisible(true);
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
