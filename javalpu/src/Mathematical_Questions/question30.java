package Mathematical_Questions;
//30.WAJP to find Greatest Common Digit(GCD) of 2 numbers?
//	      GCD of 12 and 18 is 6 (because 6 is the largest number dividing both)
//	      GCD of 4 and 9 is 1 (only common divisor is 1).
import java.util.Scanner;
public class question30 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();//12
		int b=s.nextInt();//18
		int small;
		if(a<b) {
			small=a;
		}
		else {
			small=b;
		}
		int gcd=1;
		for(int i=1;i<=small;i++) {
			if(a%i==0 && b%i==0) {
				gcd=i;
			}
		}
		System.out.println(gcd);
	}
}
