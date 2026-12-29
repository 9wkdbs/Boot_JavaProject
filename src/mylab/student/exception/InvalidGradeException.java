package mylab.student.exception;

public class InvalidGradeException extends Exception{
	
	public InvalidGradeException() {	}
	
	public InvalidGradeException(String errMessage) {
		super(errMessage);
	}
	
}
