package ExceptionTask;

public class TemperatureOutOfRangeException extends Exception{
	TemperatureOutOfRangeException(String mesg){
		super(mesg);
	}
}
