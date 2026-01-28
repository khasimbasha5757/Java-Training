package ExceptionTask;

public class InsufficientBalanceException extends Exception{
		InsufficientBalanceException(String mesg){
			super(mesg);
		}
}
