package ExceptionTask;

public class SeatUnavailableException extends Exception{
	SeatUnavailableException(String mesg){
		super(mesg);
	}
}
