package conditionalStatements;
import java.util.Scanner;
public class question11 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		String password=s.nextLine();
		if(password.length()<=6) {
			System.out.println("Weak");
		}
		else if(password.length()<9 && password.length()>6) {
			System.out.println("Medium");
		}
		else if(password.length()>=10) {
			System.out.println("Strong");
		}
	}
}
