package nexDew.example.task.service.impl;

import lombok.RequiredArgsConstructor;
import nexDew.example.task.entity.Department;
import nexDew.example.task.repository.DepartmentRepository;
import nexDew.example.task.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public Department getById(String deptId) {
        return departmentRepository.findById(deptId).orElseThrow(() -> new IllegalArgumentException("Department are not Present by This Id"));
    }

    @Override
    public Boolean deleteDepartmentById(String deptId) {
        if(!departmentRepository.existsById(deptId)){
            throw new IllegalArgumentException("Dept not fnd by id"+deptId);
        }
        departmentRepository.deleteById(deptId);
        return true;
    }
}