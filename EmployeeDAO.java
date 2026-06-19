import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {

    public void addEmployee(int id, String name, String department, double salary) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "INSERT INTO employees VALUES (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, department);
            ps.setDouble(4, salary);

            ps.executeUpdate();
            System.out.println("Employee Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewEmployees() {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "SELECT * FROM employees";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID:" + rs.getInt("id"));
                System.out.println("Name:" + rs.getString("name"));
                System.out.println("Department:" + rs.getString("department"));
                System.out.println("Salary:" + rs.getDouble("salary"));
                System.out.println("----------------");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void searchEmployee(int id) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "SELECT * FROM employees WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("ID:" + rs.getInt("id"));
                System.out.println("Name:" + rs.getString("name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));

            } else {
                System.out.println("Employee not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateEmployee(int id, String department, double salary) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String query = "UPDATE employees SET department = ?, salary = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, department);
            ps.setDouble(2, salary);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Updated Successfully!");

            } else {
                System.out.println("Employee Not Found!");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "DELETE FROM employees WHERE id =?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee deleted successfully!");

            } else {
                System.out.println("Employee Not Found!");

            }
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public void updateSalary(int id, double salary) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "UPDATE employees SET salary = ? WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Salary updated successfully!");

            } else {
                System.out.println("Employee not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}