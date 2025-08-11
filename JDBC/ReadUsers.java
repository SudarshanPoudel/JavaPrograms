import java.sql.*;

public class ReadUsers {
    public static void main(String[] args) throws SQLException {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");  
        }
        catch (ClassNotFoundException e) {
            System.out.println("Driver not found");
            return;
        }

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            String url = "jdbc:mysql://localhost:3306/jdbc";
            String user = "root";
            String password = "s650";

            conn = DriverManager.getConnection(url, user, password);
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT * FROM Users");

            System.out.println("ID - Name - age");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "  - " +
                    rs.getString("name") + " - " +
                    rs.getInt("age")
                );
            }
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        }
    }
}
