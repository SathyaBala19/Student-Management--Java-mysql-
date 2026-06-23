import java.sql.*;

public class App {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String username = "root";
        String password = "omen";

        String query = "SELECT * FROM employee2";

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(url,username,password);
        System.out.println("Connected");

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(query);

        while(rs.next()) {
            String name = rs.getString("emp_name");
            System.out.println(name);
        }

        st.close();
        con.close();
        System.out.println("Connection closed...");
    }
}
