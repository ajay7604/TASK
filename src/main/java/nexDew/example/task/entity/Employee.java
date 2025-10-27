package nexDew.example.task.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "Emp")
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    private String id;
    private String empNo;
    private String empName;
    private String jobTitle;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "WorkDept", referencedColumnName = "deptNo",foreignKey = @ForeignKey(name = "FK_EMP_DEPT"))
    private Department department;

}
