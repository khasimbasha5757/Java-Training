package ExceptionQuestion;
import java.util.Scanner;
public class HotelBooking {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);	
	String name;
		int age;
		String email;
		String creditCard;
		System.out.println("Enter Name");
		name=s.nextLine();
		System.out.println("EnterAge");
		age=s.nextInt();
		s.nextLine();
		try {
			checkAge(age);
		}
		catch(AgeException e) {
			System.out.println(e.getMessage());
			return;
		}
		System.out.println("Enter Email");
		email=s.nextLine();
		try {
			checkEmail(email);
		}
		catch(EmailException e) {
			System.out.println(e.getMessage());
			return;
		}
		System.out.println("Credit Card number");
		creditCard=s.nextLine();
		try {
			checkCredit(creditCard);
		}
		catch(creditException e) {
			System.out.println(e.getMessage());
			return;
		}
		
}

public static void checkAge(int age) throws AgeException{
	if(age>18 && age<100) {
			System.out.print("");
	}
	else {
		 throw new AgeException("Invalid Age");
	}
}
public static void checkEmail(String email) throws EmailException{
	if(email.endsWith("@example.com")) {
			System.out.println("");
	}
	else {
		 throw new EmailException("Invalid Email");
	}
}

public static void checkCredit(String creditCard) throws creditException{
	if(creditCard.length()==16) {
			System.out.println("");
	}
	else {
		 throw new creditException("Invalid Credit card number");
	}
}

}