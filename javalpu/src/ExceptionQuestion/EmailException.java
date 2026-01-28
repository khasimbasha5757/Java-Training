package ExceptionQuestion;

public class EmailException extends Throwable{
EmailException(String mesg){
	super(mesg);
}
}