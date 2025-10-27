package nexDew.example.task.controller;

import lombok.RequiredArgsConstructor;
import nexDew.example.task.entity.Department;
import nexDew.example.task.entity.Employee;
import nexDew.example.task.service.DepartmentService;
import nexDew.example.task.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;


    @GetMapping("/all")
    public ResponseEntity<List<Employee>> getAllEmployee(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/{empId}")
    public ResponseEntity<Employee> getByEmployeeById(@PathVariable String empId){
        return ResponseEntity.ok(employeeService.getById(empId));
    }

    @PostMapping("/create-employee")
    public ResponseEntity<Employee> createEmployee(@RequestBody  Employee employee ){
        return ResponseEntity.ok(employeeService.createEmployee(employee));
    }

    @DeleteMapping("/{empId}")
    public ResponseEntity<Boolean> deleteEmployeeById(@PathVariable String empId){
        return new ResponseEntity<>(employeeService.deleteEmployeeById(empId), HttpStatus.OK);
    }

}
