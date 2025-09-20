package votingapplcation.example.VotingApplication.Exceptions;

public class NoSuchEmployee extends RuntimeException {
    public NoSuchEmployee(String message) {
        super(message);
    }
}
