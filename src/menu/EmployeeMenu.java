package menu;

import java.sql.Date;
import exception.EmployeeNotFoundException;
import java.util.List;
import java.util.Scanner;
import validation.ValidationUtil;
import entity.Employee;
import service.EmployeeService;
import serviceimpl.EmployeeServiceImpl;

public class EmployeeMenu {

    Scanner sc = new Scanner(System.in);
    EmployeeService service = new EmployeeServiceImpl();

    public void start() {

        while (true) {

            System.out.println("\n========= EMPLOYEE MANAGEMENT SYSTEM =========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                addEmployee();
                break;

            case 2:
                viewAllEmployees();
                break;

            case 3:
                searchEmployee();
                break;

            case 4:
                updateEmployee();
                break;

            case 5:
                deleteEmployee();
                break;

            case 6:
                System.out.println("Thank You...");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }

    private void addEmployee() {

        Employee e = new Employee();

        while (true) {

            System.out.print("First Name : ");
            String firstName = sc.next();

            if (ValidationUtil.isValidName(firstName)) {
                e.setFirstName(firstName);
                break;
            }

            System.out.println("Invalid First Name. Try Again.");

        }
        while (true) {

            System.out.print("Last Name : ");
            String lastName = sc.next();

            if (ValidationUtil.isValidName(lastName)) {
                e.setLastName(lastName);
                break;
            }

            System.out.println("Invalid Last Name. Try Again.");

        }
        
        while (true) {

            System.out.print("Gender : ");
            String gender = sc.next();

            if (ValidationUtil.isValidGender(gender)) {
                e.setGender(gender);
                break;
            }

            System.out.println("Enter Male, Female or Other.");

        }

        while (true) {

            System.out.print("Age : ");
            int age = sc.nextInt();

            if (ValidationUtil.isValidAge(age)) {
                e.setAge(age);
                break;
            }

            System.out.println("Age must be between 18 and 60.");

        }
        while (true) {

            System.out.print("Email : ");
            String email = sc.next();

            if (ValidationUtil.isValidEmail(email)) {
                e.setEmail(email);
                break;
            }

            System.out.println("Invalid Email.");

        }

        while (true) {

            System.out.print("Phone : ");
            String phone = sc.next();

            if (ValidationUtil.isValidPhone(phone)) {
                e.setPhone(phone);
                break;
            }

            System.out.println("Invalid Phone Number.");

        }
        System.out.print("Designation : ");
        e.setDesignation(sc.next());

        while (true) {

            System.out.print("Salary : ");
            double salary = sc.nextDouble();

            if (ValidationUtil.isValidSalary(salary)) {
                e.setSalary(salary);
                break;
            }

            System.out.println("Salary must be greater than 0.");

        }

        System.out.print("Hire Date (yyyy-mm-dd): ");
        e.setHireDate(Date.valueOf(sc.next()));

        System.out.print("City : ");
        e.setCity(sc.next());

        if(service.addEmployee(e))
            System.out.println("Employee Added Successfully.");
        else
            System.out.println("Failed.");
    }

    private void viewAllEmployees() {

        List<Employee> list = service.getAllEmployees();

        for(Employee e : list) {
            System.out.println(e);
        }
    }

    private void searchEmployee() {

        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        try {

            Employee e = service.getEmployeeById(id);
            System.out.println(e);

        } catch (EmployeeNotFoundException e) {

            System.out.println(e.getMessage());

        }
    }

    private void updateEmployee() {

        Employee e = new Employee();

        System.out.print("Employee ID : ");
        e.setEmpId(sc.nextInt());

        System.out.print("First Name : ");
        e.setFirstName(sc.next());

        System.out.print("Last Name : ");
        e.setLastName(sc.next());

        System.out.print("Gender : ");
        e.setGender(sc.next());

        System.out.print("Age : ");
        e.setAge(sc.nextInt());

        System.out.print("Email : ");
        e.setEmail(sc.next());

        System.out.print("Phone : ");
        e.setPhone(sc.next());

        System.out.print("Designation : ");
        e.setDesignation(sc.next());

        System.out.print("Salary : ");
        e.setSalary(sc.nextDouble());

        System.out.print("Hire Date (yyyy-mm-dd): ");
        e.setHireDate(Date.valueOf(sc.next()));

        System.out.print("City : ");
        e.setCity(sc.next());

        if(service.updateEmployee(e))
            System.out.println("Updated Successfully.");
        else
            System.out.println("Update Failed.");
    }

    private void deleteEmployee() {

        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();

        if(service.deleteEmployee(id))
            System.out.println("Deleted Successfully.");
        else
            System.out.println("Delete Failed.");
    }
    private void searchEmployeeByName() {

        System.out.print("Enter Name : ");
        String name = sc.next();

        List<Employee> list = service.searchEmployeeByName(name);

        if (list.isEmpty()) {
            System.out.println("No Employee Found.");
        } else {
            for (Employee e : list) {
                System.out.println(e);
            }
        }
    }

}