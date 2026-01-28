package ExceptionTask;
public class Tickets {
public static void main(String[] args) {
	int available=105;
	int requested=102;
	try {
		check(available,requested);
	}
	catch(SeatUnavailableException e) {
		System.out.println(e.getMessage());
	}
}
public static void check(int available,int requested) throws SeatUnavailableException{
	if(available>requested) {
		System.out.println("Done the remaining are : "+(available-requested));
	}
	else {
		throw new SeatUnavailableException("No it is not available ");
	}
}
}
