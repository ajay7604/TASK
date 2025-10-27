package nexDew.example.task.repository;

import nexDew.example.task.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department , String> {

}
