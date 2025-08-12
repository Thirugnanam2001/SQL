package jdbc;

import java.sql.*;

public class Test {
    public static void main(String[] args) {
        String query = "select * from customers";
        try (Connection connection = DriverManager.getConnection( "jdbc:mysql://localhost/emp_Details?user=root&password=Thiru$2001")) {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                System.out.println(resultSet.getInt(1) + " " + resultSet.getString(2));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
