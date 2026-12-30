package mylab.student.exception;

public class InvalidGradeException extends Exception {
	// Exception handling invalid grades
	public InvalidGradeException(String errorMsg) {
		super(errorMsg);
	}

}
