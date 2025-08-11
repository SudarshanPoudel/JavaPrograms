import java.sql.*;

public class Transactions {
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "s650");
            stmt = conn.createStatement();
            conn.setAutoCommit(false);

            stmt.executeUpdate("UPDATE ACCOUNT SET amount=amount-1000 WHERE id=1");
            stmt.executeUpdate("UPDATE ACCOUNT SET amount=amount+1000 WHERE id=2");
            conn.commit();

            rs = stmt.executeQuery("SELECT * from ACCOUNT");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getInt("amount"));
            }
        }
        finally{
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
        
    }
}
