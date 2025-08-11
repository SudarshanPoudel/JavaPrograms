import java.sql.*;

public class TestPreparedStatement {
    
    public static void main(String[] args) throws SQLException
    {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e){
            e.printStackTrace();
        }

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "s650");
            stmt = conn.prepareStatement("UPDATE Users SET name = ? WHERE id = ?");
            
            stmt.setString(1, "Krish");
            stmt.setInt(2, 2);

            stmt.executeUpdate();
        }

        finally{
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
    }
    
}
