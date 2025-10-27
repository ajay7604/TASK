package nexDew.example.task.service.impl;

import lombok.RequiredArgsConstructor;
import nexDew.example.task.entity.Employee;
import nexDew.example.task.repository.EmployeeRepository;
import nexDew.example.task.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private final EmployeeRepository employeeRepository;


    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }


    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getById(String empId) {
        return employeeRepository.findById(empId).orElseThrow(() -> new IllegalArgumentException("employee is not Present by This Id"));
    }


    @Override
    public Boolean deleteEmployeeById(String empId) {
        if(!employeeRepository.existsById(empId)){
            throw new IllegalArgumentException("empid not fnd by id"+empId);
        }
        employeeRepository.deleteById(empId);
        return true;
    }
}
