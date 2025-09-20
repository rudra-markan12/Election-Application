package votingapplcation.example.VotingApplication.Exceptions;

import org.springframework.validation.BindingResult;

public class MethodArguementNotValidation extends RuntimeException {

    private final BindingResult bindingResult;

    public MethodArguementNotValidation(String message, BindingResult bindingResult) {
        super(message);
        this.bindingResult = bindingResult;
    }

    public BindingResult getBindingResult() {
        return bindingResult;
    }
}
