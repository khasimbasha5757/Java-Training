package conditionalStatements;
import java.util.Scanner;
public class question8 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int balance=s.nextInt();
		int withdrawal=s.nextInt();
		if(balance>=withdrawal && withdrawal%100==0) {
			System.out.println("It is eligible for withdrawal");
		}
		else {
			System.out.println("No it is not eligible");
		}
	}
}