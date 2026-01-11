import dao.EmployeeDao;
import model.Employee;

import java.util.List;
import java.util.Scanner;

public class EmployeeMain {

    private static int empIdCounter = 1001; // auto-generate ID

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDao dao = new EmployeeDao();

        int choice;

        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // Add Employee
                    int empId = empIdCounter++;

                    sc.nextLine(); // consume newline
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter salary: ");
                    double salary = sc.nextDouble();

                    if (salary <= 0) {
                        System.out.println("Salary must be greater than 0");
                        break;
                    }

                    Employee emp = new Employee(empId, name, dept, salary);

                    if (dao.addEmp(emp)) {
                        System.out.println("Employee added successfully with ID: " + empId);
                    } else {
                        System.out.println("Failed to add employee");
                    }
                    break;

                case 2: // View All
                    List<Employee> list = dao.getAllEmployees();

                    if (list.isEmpty()) {
                        System.out.println("No employees found");
                    } else {
                        System.out.println("\nID | Name | Department | Salary");
                        for (Employee e : list) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 3: // Search
                    System.out.print("Enter employee ID: ");
                    int searchId = sc.nextInt();

                    Employee found = dao.getEmployeeById(searchId);

                    if (found != null) {
                        System.out.println("Employee Found:");
                        System.out.println(found);
                    } else {
                        System.out.println("Employee not found");
                    }
                    break;

                case 4: // Update
                    System.out.print("Enter employee ID to update: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new department: ");
                    String newDept = sc.nextLine();

                    System.out.print("Enter new salary: ");
                    double newSalary = sc.nextDouble();

                    Employee updateEmp = new Employee(updateId, newName, newDept, newSalary);

                    if (dao.updateEmployee(updateEmp)) {
                        System.out.println("Employee updated successfully");
                    } else {
                        System.out.println("Update failed");
                    }
                    break;

                case 5: // Delete
                    System.out.print("Enter employee ID to delete: ");
                    int deleteId = sc.nextInt();

                    if (dao.deleteEmployee(deleteId)) {
                        System.out.println("Employee deleted successfully");
                    } else {
                        System.out.println("Delete failed");
                    }
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        sc.close();
    }
}
