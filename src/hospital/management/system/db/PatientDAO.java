/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.management.system.db;

/**
 *
 * @author big_d
 */




import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class PatientDAO {

   
    public void saveNewPatientDetails(int id, String name, String contactNo, int age, String gender, String bloodGroup, String address, String history) throws SQLException {
        Connection con = null;
        PreparedStatement pstat = null;

        
        String sql = "INSERT INTO patient(id, name, contactNo, age, gender, bloodGroup, address, major_disease) VALUES( ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            con = DBConniction.getConnection();
            pstat = con.prepareStatement(sql);

            
            pstat.setInt(1, id); 
            pstat.setString(2, name);
            pstat.setString(3, contactNo);
            pstat.setInt(4, age); 
            pstat.setString(5, gender);
            pstat.setString(6, bloodGroup);
            pstat.setString(7, address);
            pstat.setString(8, history);
            
            pstat.executeUpdate();

        } finally {
           
            try {
                if (pstat != null) pstat.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "خطأ في إغلاق موارد قاعدة البيانات.", "خطأ", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    
    public int getMaxPatientId() throws SQLException {
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;
        int maxId = 0;

        try {
            con = DBConniction.getConnection();
            stmt = con.createStatement();
            
            
            String sql = "SELECT MAX(id) FROM patient";
            rs = stmt.executeQuery(sql);

            if (rs.next()) {
                maxId = rs.getInt(1); 
            }
            return maxId;

        } finally {
            
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
            }
        }
    }
    
   
}