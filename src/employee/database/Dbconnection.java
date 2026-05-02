import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection 
{
    public static void main(String[] args)
    {
        try
        {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/fsad-s5",
                "root",
                "Praveen19"
            );

            System.out.println("Database connected successfully!");

            con.close();
        }
        catch (ClassNotFoundException e)
        {
            System.out.println("MySQL Driver not found");
        }
        catch (SQLException e)
        {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }
}
