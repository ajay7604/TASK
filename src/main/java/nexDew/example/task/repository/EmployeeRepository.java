package nexDew.example.task.repository;

import nexDew.example.task.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository  extends JpaRepository<Employee ,String> {
}
