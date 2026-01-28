package Methods;
import java.util.Scanner;
public class question1 {
	public static void res() {
		Scanner s=new Scanner(System.in);
		int a = s.nextInt();
		int b= 123;
		
		while(a!=b) {
			System.out.println("It is wrong password");
			a=s.nextInt();
		}
		System.out.println("It is correct");
		
	}
	public static void main(String args[]) {
		res();
		
	}
}
