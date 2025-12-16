import java.util.InputMismatchException;

public class CustomInputMismatchException extends InputMismatchException{
	public String errorMessage = "Default error message.";
	public CustomInputMismatchException(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public CustomInputMismatchException() {
		
	}
}
