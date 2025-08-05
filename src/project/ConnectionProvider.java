/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
import java.sql.*;


/**
 *
 * @author Shruti Sawant
 */
public class ConnectionProvider {
    public static Connection getCon()
    {
        try{
            //Class.forName("com.mysql.jdbc.Driver");
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bms","root","shruti@890s");
            return con;
            
            
        }
        catch(Exception e)
        {
            return null;
        }
    }
            
    
}
