package serviceimpl;

import java.util.List;
import exception.EmployeeNotFoundException;
import java.util.regex.Pattern;
import validation.ValidationUtil;

import dao.EmployeeDAO;
import daoimpl.EmployeeDAOImpl;
import entity.Employee;
import service.EmployeeService;

public class EmployeeServiceImpl implements EmployeeService {

    EmployeeDAO dao = new EmployeeDAOImpl();
    private boolean isValidEmail(String email) {

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        return Pattern.matches(regex, email);
    }
    private boolean isValidPhone(String phone) {

        return phone.matches("[6-9][0-9]{9}");

    }

    @Override
    public boolean addEmployee(Employee employee) {

        if (!ValidationUtil.isValidName(employee.getFirstName())) {
            System.out.println("Invalid First Name");
            return false;
        }

        if (!ValidationUtil.isValidName(employee.getLastName())) {
            System.out.println("Invalid Last Name");
            return false;
        }

        if (!ValidationUtil.isValidEmail(employee.getEmail())) {
            System.out.println("Invalid Email");
            return false;
        }

        if (!ValidationUtil.isValidPhone(employee.getPhone())) {
            System.out.println("Invalid Phone Number");
            return false;
        }

        if (!ValidationUtil.isValidAge(employee.getAge())) {
            System.out.println("Invalid Age");
            return false;
        }

        if (!ValidationUtil.isValidSalary(employee.getSalary())) {
            System.out.println("Invalid Salary");
            return false;
        }

        if (!ValidationUtil.isValidGender(employee.getGender())) {
            System.out.println("Invalid Gender");
            return false;
        }

        return dao.addEmployee(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return dao.getAllEmployees();
    }

    @Override
    public Employee getEmployeeById(int id) throws EmployeeNotFoundException {

        Employee employee = dao.getEmployeeById(id);

        if (employee == null) {
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
        }

        return employee;
    }
    
    @Override
    public boolean updateEmployee(Employee employee) {
        return dao.updateEmployee(employee);
    }

    @Override
    public boolean deleteEmployee(int id) {
        return dao.deleteEmployee(id);
    }
    @Override
    public List<Employee> searchEmployeeByName(String name) {
        return dao.searchEmployeeByName(name);
    }
}