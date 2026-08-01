package service;

import java.util.List;
import entity.Employee;
import exception.EmployeeNotFoundException;

public interface EmployeeService {

    boolean addEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(int id) throws EmployeeNotFoundException;

    boolean updateEmployee(Employee employee);

    boolean deleteEmployee(int id);

    // Add this
    List<Employee> searchEmployeeByName(String name);
}