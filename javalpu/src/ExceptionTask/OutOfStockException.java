package ExceptionTask;

public class OutOfStockException extends Exception{
	OutOfStockException(String mesg){
		super(mesg);
	}
}
