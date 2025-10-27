package nexDew.example.task.service;


import nexDew.example.task.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getById(String empId);

    Employee createEmployee(Employee employee);

    Boolean  deleteEmployeeById(String empId);

}
