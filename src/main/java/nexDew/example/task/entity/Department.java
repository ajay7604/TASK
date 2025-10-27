package nexDew.example.task.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "DEPARTMENT")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department {

    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)

    private String deptNo;
    private String deptName;
    private String managerNo;
    private String adminDept;
    private String location;


    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    @JsonManagedReference

    private List<Employee> employees;
}