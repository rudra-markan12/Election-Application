    package votingapplcation.example.VotingApplication.DTO;

    import jakarta.validation.constraints.Min;
    import jakarta.validation.constraints.Size;

    public class EmpDto {

        @Size(min = 1)
        private String ename;

        @Min(value = 10000, message = "Salary at least 10000")
        private Integer salary;

        public String getEname() {
            return ename;
        }

        public void setEname(String ename) {
            this.ename = ename;
        }

        public Integer getSalary() {
            return salary;
        }

        public void setSalary(Integer salary) {
            this.salary = salary;
        }

    } 
