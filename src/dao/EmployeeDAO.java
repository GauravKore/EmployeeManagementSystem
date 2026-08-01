package dao;

import java.util.List;
import entity.Employee;

public interface EmployeeDAO {

    boolean addEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(int id);

    boolean updateEmployee(Employee employee);

    boolean deleteEmployee(int id);

    // NEW METHODS
    List<Employee> searchEmployeeByName(String name);

    boolean emailExists(String email);
}