package conditionalStatements;
import java.util.Scanner;
public class question1 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		if(a%2==0)
			System.out.println("It is even number");
		else
			System.out.println("It is an odd number");
	}
}
