// Change filename from ErrorResponse.java → ApiErrorResponse.java
package votingapplcation.example.VotingApplication.Exceptions;

public class ApiErrorResponse {

    private Integer statuscode;
    private String messageString;

    public ApiErrorResponse() {
    }

    public ApiErrorResponse(Integer statuscode, String messageString) {
        this.statuscode = statuscode;
        this.messageString = messageString;
    }

    public Integer getStatuscode() {
        return statuscode;
    }

    public void setStatuscode(Integer statuscode) {
        this.statuscode = statuscode;
    }

    public String getMessageString() {
        return messageString;
    }

    public void setMessageString(String messageString) {
        this.messageString = messageString;
    }
}
