import java.sql.*;

public class CRUDExample {
    public static void main(String[] args) throws SQLException
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e){
            System.out.println("Driver not found");
        }

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "s650");
            stmt = conn.createStatement();
            
            String sql = """
                CREATE TABLE Books(
                    id INT PRIMARY KEY,
                    name VARCHAR(100) NOT NULL
                );
                """;
            
            stmt.executeUpdate(sql);

            sql = """
                INSERT INTO Books (id, name)
                VALUES
                (1, 'Ramayen'),
                (2, 'Mahabharat');
                """;
            
            stmt.executeUpdate(sql);
            stmt.executeUpdate("UPDATE Books SET name = 'Ramayena' WHERE id = 1");
            rs = stmt.executeQuery("SELECT * from Books");
            
            while(rs.next())
            {
                System.out.println(rs.getInt("id") + " - " + rs.getString("name"));
            }

            stmt.executeUpdate("DROP TABLE Books");
        }
        finally{
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }

    }
}
