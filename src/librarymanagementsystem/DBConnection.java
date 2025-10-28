package librarymanagementsystem;
import java.sql.*;
//import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
//import javax.swing.table.DefaultTableModel;
//import javax.swing.JOptionPane;


public class DBConnection extends javax.swing.JFrame {
    
    PreparedStatement pst;
    Connection con;
    
    public void Connect() {
        try {
            Class.forName("com.mysql.jdbc.Driver");//Register MySql driver
            con = DriverManager.getConnection("jdbc:mysql://localhost/librarydb", "root", "");
            System.out.println("Connected Successfully");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DBConnection.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
        }
    }
}
