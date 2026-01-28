package conditionalStatements;
import java.util.Scanner;
public class question6 {
public static void main(String args[]) {
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	if(a>10 && a<20) {
		System.out.println("The given number is present between 10 and 20");
	}
	else {
		System.out.println("It is not present");
	}
}
}
