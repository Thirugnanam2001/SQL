package hibernate;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
    public class EasyJDBCInsert {
        public static void main(String[] args) {
            // 1. Database connection details
//            String url = "jdbc:mysql://localhost:3306/emp_Details"; // Your DB name
//            String user = "root"; // Your DB username
//            String pass = "Thiru$2001"; // Your DB password

            try {
                // 2. Connect to the database
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost/emp_Details?user=root&password=Thiru$2001");
                // 3. Create a statement
                Statement stmt = con.createStatement();
                // 4. Insert employee records
                stmt.executeUpdate("INSERT INTO employee VALUES (101, 'Jenny', 25, 10000)");
                stmt.executeUpdate("INSERT INTO employee VALUES (102, 'Jacky', 30, 20000)");
                stmt.executeUpdate("INSERT INTO employee VALUES (103, 'Joe', 20, 40000)");
                stmt.executeUpdate("INSERT INTO employee VALUES (104, 'John', 40, 80000)");
                stmt.executeUpdate("INSERT INTO employee VALUES (105, 'Shameer', 25, 90000)");
                // 5. Close connection
                con.close();
                System.out.println(" Records inserted successfully!");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }


