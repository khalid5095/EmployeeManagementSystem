package dao;
import model.Employee;
import util.DbConnection;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
public class EmployeeDao {
    //add employee
    public boolean addEmp(Employee emp){
        String sql="insert into employee(empId,name,department,salary)values(?,?,?,?)";
        try {
            Connection con=DbConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());

            return ps.executeUpdate()>0;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    //veiw all employees
    public List<Employee>getAllEmployees(){
        List<Employee>list=new ArrayList<>();
        String sql="select * from employee";
        try {
            Connection con=DbConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs= ps.executeQuery();
            while (rs.next()){
                Employee emp=new Employee(
                rs.getInt("empid"),
                 rs.getString("name"),
                 rs.getString("department"),
                 rs.getDouble("salary")
            );
                list.add(emp);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return list;
    }
    // 3️⃣ Search Employee by ID
    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employee WHERE empid = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("empid"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // 4️⃣ Update Employee
    public boolean updateEmployee(Employee emp) {
        String sql = "UPDATE employee SET name=?, department=?, salary=? WHERE empid=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setDouble(3, emp.getSalary());
            ps.setInt(4, emp.getEmpId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 5️⃣ Delete Employee
    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE empid=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

