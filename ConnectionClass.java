package Cab_Booking;
import java.sql.*;

public class ConnectionClass 
{
    static Connection con;
    
    public static Connection getConnection()
    {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/cab_management","root","piya@1234");
           
            
            if(con.isClosed())
            {
                System.out.println("Yes ");
            }
            else
            {
                System.out.println("No ");
            }
            
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
        return con;
    }
  
}
