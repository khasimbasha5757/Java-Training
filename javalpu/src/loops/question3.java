package loops;
import java.util.Scanner;
public class question3 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b,c;
		c=0;
		while(a!=0) {
			b=a%10;
			c+=b;
			a=a/10;
		}
		System.out.println(c);
	}
}
