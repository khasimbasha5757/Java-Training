package Methods;
//import java.util.Scanner;
public class question9 {
	public static void main(String args[]) {
		int a=12345;
		int b=0;
		int c=0;
		while(a>0) {
			b=a%10;
			c=c*10+b;
			a=a/10;
		}
		System.out.println(c);
	}
}
