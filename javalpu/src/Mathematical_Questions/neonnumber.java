package Mathematical_Questions;
import java.util.Scanner;
//35.WAJP to check given number is Neon Number or Not?
//	       the sum of digits of its square equals the number.
//	              9 -> 92 = 81 -> 8+1 = 9
public class neonnumber {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=a*a;
		int c;
		int d=0;
		while(b>0) {
			c=b%10;
			d+=c;
			b=b/10;
		}
		if(a==d) {
			System.out.println("It is a neon number");
		}
		else {
			System.out.println("It is not a neon number");
		}
	}
}
