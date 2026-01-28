package Mathematical_Questions;
import java.util.Scanner;
public class spynumber {
		public static void main(String[] args) {
			Scanner s=new Scanner(System.in);
			int a=s.nextInt();
			int b,c,d;
			int z=a;
			c=0;
			d=1;
			while(a>0) {
				b=a%10;
				c+=b;
				a=a/10;
			}
			while(z>0) {
				b=z%10;
				d*=b;
				z=z/10;
			}
			if(c==d) {
				System.out.println("It is a spy number");
			}
			else {
				System.out.println("It is not a spy number");
			}
		}
}
