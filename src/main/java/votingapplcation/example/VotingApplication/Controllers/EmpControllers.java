package votingapplcation.example.VotingApplication.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import votingapplcation.example.VotingApplication.DTO.EmpDto;
import votingapplcation.example.VotingApplication.Entity.EmpEntity;
import votingapplcation.example.VotingApplication.Exceptions.MethodArguementNotValidation;
import votingapplcation.example.VotingApplication.Service.EmpService;

// refleciton is an method in which spring get the private data when there were code excution but is was time containing
@RestController
@RequestMapping("/api/emp")
public class EmpControllers {

    @Autowired
    private EmpService empService;


    public EmpControllers(EmpService empService) {
        this.empService = empService;
    }

    // Requestbody mein postman se data aata hai jo ki json form mein rehta hai wo
    // json format ko apke employyeee object mein convert krne k liye RequestBody ka
    // use hota hai

    @PostMapping("/add")
    public String addEmployeee(@Valid @RequestBody EmpEntity empEntity, BindingResult result) {
        if (result.hasErrors()) {
            throw new MethodArguementNotValidation("Validation failed", result);
        }

        return empService.addEmp(empEntity);
    }

    @GetMapping("/{empid}")
    public EmpEntity findEmployeeById(@PathVariable Integer empid) {

        return empService.getEmp(empid);
    }

    // valid hamesha Requestbody k pehle he ayega

    // Pathvariable se filtering hogi
    @PutMapping("/{empid}")
    public String UpdateEmployee(@PathVariable Integer empid, @Valid @RequestBody EmpDto empEntity, BindingResult result) {

        if (result.hasErrors()) {
            throw new MethodArguementNotValidation("Updated not be done due to some issue", result);
        }
        return empService.updateEmp(empid, empEntity);
    }

}
