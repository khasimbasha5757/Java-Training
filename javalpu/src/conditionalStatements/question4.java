package conditionalStatements;
import java.util.Scanner;
public class question4 {
public static void main(String args[]) {
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	if(a%5==0 && a%3==0) {
		System.out.println("It is divisible by both 5 and 3");
	}
	else {
		System.out.println("It is not divisible by both 5 and 3");
	}
}
}
