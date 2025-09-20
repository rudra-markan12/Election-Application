package votingapplcation.example.VotingApplication.Exceptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

// create bean component 
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = NoSuchEmployee.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse handleNoSuchEmployee(NoSuchEmployee ex) {
        return new ApiErrorResponse(HttpStatus.CONFLICT.value(), ex.getMessage());
    }

    @ExceptionHandler(value = EmployeeAlreadyExist.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ApiErrorResponse handleEmployeAlreadyPresetn(EmployeeAlreadyExist employeeAlreadyExist) {

        return new ApiErrorResponse(HttpStatus.NOT_FOUND.value(), employeeAlreadyExist.getMessage());
    }

    @ExceptionHandler(value = MethodArguementNotValidation.class)
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidation(
            MethodArguementNotValidation eNotValidation) {
        Map<String, String> map = new HashMap<>();

        BindingResult bindingResult = eNotValidation.getBindingResult();

        List<FieldError> list = bindingResult.getFieldErrors();

        for (FieldError fieldError : list) {
            map.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public ApiErrorResponse handleException(Exception exception) {

        return new ApiErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), exception.getMessage());
    }
}
