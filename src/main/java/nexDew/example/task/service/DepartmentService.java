package nexDew.example.task.service;


import nexDew.example.task.entity.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> getAllDepartments();

    Department getById(String deptId);

    Department createDepartment(Department department);

    Boolean  deleteDepartmentById(String deptId);
}