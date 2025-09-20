package votingapplcation.example.VotingApplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import votingapplcation.example.VotingApplication.DTO.EmpDto;
import votingapplcation.example.VotingApplication.Entity.EmpEntity;
import votingapplcation.example.VotingApplication.Exceptions.EmployeeAlreadyExist;
import votingapplcation.example.VotingApplication.Exceptions.NoSuchEmployee;
import votingapplcation.example.VotingApplication.Repo.EmpRepo;

@Service
public class EmpService {

    @Autowired
    // Feild Injuction
    private EmpRepo empRepo;

    // Construtor Injuction

    public EmpService(EmpRepo empRepo) {
        this.empRepo = empRepo;
    }

    public String addEmp(EmpEntity emp) {

        EmpEntity newemp = empRepo.findByEname(emp.getEname()).orElse(null);

        if (newemp != null) {
            throw new EmployeeAlreadyExist("Employee " + emp.getEname() + " already exist"); // runtime nhi lagengge to
                                                                                             // hamari class checked bn
                                                                                             // jayegi or agr runtime
                                                                                             // lga lete hai to class
                                                                                             // uncheckded bn jayegi
                                                                                             // wohi hme chiye
        }

        empRepo.save(emp);

        return "Employee has been added";
    }

    public EmpEntity getEmp(Integer id) {
        EmpEntity e2 = empRepo.findById(id).orElse(null);
        if (e2 == null) {
            throw new NoSuchEmployee("Employee didn't exist");
        }

        return e2;
    }

    public String updateEmp(Integer id, EmpDto emp) {
        EmpEntity newemp = empRepo.findById(id).orElse(null);
        if (newemp == null) {
            throw new NoSuchEmployee("NO EMPLOYEE EXIST");
        }

        boolean one = false;
        if (emp.getEname() != null) {
            newemp.setEname(emp.getEname());
            one = true;

        }

        boolean two = false;
        if (emp.getEname() == null && emp.getSalary() == null) {
            throw new RuntimeException("Empty object were not alow");
        }
        if (emp.getSalary() != null) {
            newemp.setSalary(emp.getSalary());
            two = true;
        }

        empRepo.save(newemp);

        if (one || two) {
            if (one) {
                return "Name updated successfuly";
            } else {
                return "Salary updated successfully";
            }
        } else {

            return "Employee updated successfuly";
        }
    }
}
