package votingapplcation.example.VotingApplication.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "EmpTable")
public class EmpEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   
    private Integer empid;
    @NotBlank(message = "Employee name must be requried")
    private String ename;

    @NotNull(message = "Salary is requried")
    @Min(value = 10000 , message = "Salary must be  10000")
    private Integer salary;

    public EmpEntity() {
    }

    public EmpEntity(Integer empid, String ename, Integer salary) {
        this.empid = empid;
        this.ename = ename;
        this.salary = salary;
    }

    public Integer getEmpid() {
        return empid;
    }

    public void setEmpid(Integer empid) {
        this.empid = empid;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

}
