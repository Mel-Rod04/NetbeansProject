package project;

import java.sql.*;

/**
 *
 * @author MELROY
 */
public class ConnectionProvider {
    public static Connection getCon()
    {
        try{
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gms","root","root");
            return con;
        }catch(Exception e){
            return null;
        }
    }
}
