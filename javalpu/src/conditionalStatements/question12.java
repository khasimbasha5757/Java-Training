package conditionalStatements;
import java.util.Scanner;
public class question12 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int age=s.nextInt();
		if(age<12) {
			System.out.println(100);
		}
		if(age>12 && age<=60) {
			System.out.println(200);
		}
		if(age>60) {
			System.out.println(150);
		}
	}
}
