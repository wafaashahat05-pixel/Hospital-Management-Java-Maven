/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author FAST
 */
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;



public class ConnectionProvider {
    
    public static  Connection getCon(){
        try {
          Class.forName("com.mysql.cj.jdbc.Driver");
           JOptionPane.showMessageDialog(null, "SUCSSESFULLY ADDED");
          Connection con= DriverManager.getConnection("jdbc:mysql://localhost:/project","root","1234");
          return con;
        } catch (HeadlessException | ClassNotFoundException | SQLException e) {
            
            
            return  null;
        }
        
    
    
    
    
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
