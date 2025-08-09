
package javaapplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;




public class TransportDetails extends javax.swing.JFrame {

    
    public TransportDetails() {
        initComponents();
        
    }

        
    @SuppressWarnings("unchecked")
    
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();

       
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


    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        String name=Name.getName();
         String transportType = (String) jComboBox1.getSelectedItem();
         System.out.println(transportType);
        String vehicleType = (String) jComboBox2.getSelectedItem();
        System.out.println(vehicleType);
        String dist=jTextField1.getText();
        System.out.println(dist);
        int distance=Integer.parseInt(dist);
        String destinaton=jTextField2.getText();
        TransportClass t=new TransportClass(transportType, vehicleType, distance, destinaton);
        double cost=t.calculateCost(transportType, vehicleType, distance);
        t.findDate();
        
        try{
            
            String sql="INSERT INTO `transport`(`vehicle`, `transportType`, `Rent`, `Destination`, `request`, `Customer`, `PackingDate`, `delivaryDate`, `Distance`) VALUES (?,?,?,?,?,?,?,?,?)";
            Connection connect=DriverManager.getConnection("jdbc:mysql://localhost:3306/test1?zeroDateTimeBehavior=CONVERT_TO_NULL","root","");
            PreparedStatement pst;
            pst = connect.prepareStatement(sql);
            pst.setString(1,vehicleType);
            pst.setString(2,transportType);
            pst.setString(4,destinaton);
            pst.setDouble(3,cost);
            System.out.println(cost);
            pst.setString(5,"pending");
            pst.setString(6, "hello");
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Shipping request was sent.Wait for manager response.", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
        }   
            
        catch(SQLException e){
            System.out.println(e);
        }        
        new CustomerAccess().setVisible(true);
        this.dispose();
    }

    private void formWindowClosed(java.awt.event.WindowEvent evt) {
        new CustomerAccess().setVisible(true);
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
            java.util.logging.Logger.getLogger(TransportDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TransportDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TransportDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TransportDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
               
                   new TransportDetails().setVisible(true);
               
            }
        });
    }

   
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    
}
class TransportClass {
    String transportType,vehicleType,destination,currentFormattedDate,newFormattedDate;
    double cost;
    int distance;
    Scanner in=new Scanner(System.in);
    TransportClass(){
        transportType="";
        vehicleType="";
        cost=0.0;
        distance=0;
        destination="";
    }
    TransportClass(String transportType,String vehicleString,int distance,String dest){
        this.transportType=transportType;
        vehicleType=vehicleString;
        this.distance=distance;
        destination=dest;
    }
    void findDate() {
         
        LocalDate currentDate = LocalDate.now();

        LocalDate newDate;
       
        if(distance<400)
       
        {    
            newDate = currentDate.plusDays(1);
        }
        else if(distance>=400 && distance<1000){
            
            newDate = currentDate.plusDays(4);
        }
        else if(distance>=1000 && distance<1700){
            
            newDate = currentDate.plusDays(8);
        }
        else if(distance>=1700 && distance<2500){
            
            newDate = currentDate.plusDays(12);
        }
        else if(distance>=2500 && distance<3200){
            
            newDate = currentDate.plusDays(20);
        }
        else{
            
            newDate = currentDate.plusDays(30);
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        currentFormattedDate = currentDate.format(formatter);
        newFormattedDate = newDate.format(formatter);
        
    }
    String packDate(){
        return currentFormattedDate;
    }
    String deliveryDate(){
        return newFormattedDate;
    }
    double calculateCost(String transportType,String vehicleType,int distance){
        if(transportType=="INTERNATIONAL"){
            if(vehicleType=="RAILWAYS"){
                for(int i=0;i<distance;i++){
                    cost=cost+(i*2.5);
                }
            }
            else if (vehicleType=="ROADWAYS") {
                for(int i=0;i<=distance;i++){
                    cost=cost+(i*3.25);
                }
            }
            else if(vehicleType=="WATERWAYS"){
                for(int i=0;i<=distance;i++){
                    cost=cost+(i*2);
                }
            }
            else if(vehicleType=="AIRWAYS"){
                for(int i=0;i<=distance;i++){
                    cost=cost+(i*4);
                }
            }
        }
        else{
            if(vehicleType=="RAILWAYS"){
                for(int i=0;i<distance;i++){
                    cost=cost+(i*0.25);
                }
            }
            else if (vehicleType=="ROADWAYS") {
                for(int i=0;i<=distance;i++){
                    cost=cost+(i*1.25);
                }
            }
            else if(vehicleType=="WATERWAYS"){
                for(int i=0;i<=distance;i++){
                    cost=cost+(i*0.5);
                }
            }
            else if(vehicleType=="AIRWAYS"){
                for(int i=0;i<=distance;i++){
                    cost=cost+(i*1.5);
                }
            }
        }
        return cost;   
    }
    void displayTransportDetails(){
        System.out.println("\nTransport type : "+transportType+"\nVehicle type : "+vehicleType+"\nDistance : "+distance+"\nTotal cost : "+cost);
    }
    
}
