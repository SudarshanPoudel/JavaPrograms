import java.sql.*;
import javax.sql.rowset.*;

public class RowSetExample {
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        CachedRowSet crs = null;

        try {
            RowSetFactory factory = RowSetProvider.newFactory();
            crs = factory.createCachedRowSet();

            crs.setUrl("jdbc:mysql://localhost:3306/jdbc");
            crs.setUsername("root");
            crs.setPassword("s650");

            crs.setCommand("SELECT * from Users");
            crs.execute();

            crs.last();
            printLine(crs);
            
            crs.absolute(1);
            printLine(crs);
            
            crs.updateString("name", "Sudarshan");
            printLine(crs);
        }
        finally{
            crs.close();
        }
    }
    
    public static void printLine(CachedRowSet crs) throws SQLException{
        System.out.println(crs.getInt("id") + " - " + crs.getString("name")); 
    }
}
