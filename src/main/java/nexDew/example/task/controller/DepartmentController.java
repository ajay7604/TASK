package nexDew.example.task.controller;

import lombok.RequiredArgsConstructor;
import nexDew.example.task.entity.Department;
import nexDew.example.task.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;



    @GetMapping("/all")
    public ResponseEntity<List<Department>> getAllDepartment(){
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @GetMapping("/{deptId}")
    public ResponseEntity<Department> getByDepartmentId(@PathVariable String deptId){
        return ResponseEntity.ok(departmentService.getById(deptId));
    }

    @PostMapping("/create-department")
    public ResponseEntity<Department> createDepartMent(@RequestBody Department department ){
        return ResponseEntity.ok(departmentService.createDepartment(department));
    }

    @DeleteMapping("/{deptId}")
    public ResponseEntity<Boolean> deleteDepartMentById(@PathVariable String deptId){
        return new ResponseEntity<>(departmentService.deleteDepartmentById(deptId), HttpStatus.OK);
    }


}