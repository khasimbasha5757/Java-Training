package Mathematical_Questions;
import java.util.Scanner;
public class question5prime_or_composite {
	public static boolean prime(int a) {
		boolean isprime=true;
		if(a<=1) {
			isprime=false;
		}
		for(int i=2;i*i<=a;i++) {
			if(a%i==0) {
				isprime=false;
			}
		}
		return isprime;
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		if(prime(a)) {
			System.out.println("It is prime");
		}
		else {
			System.out.println("It is a composite");
		}
	}
}
