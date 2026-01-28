package Mathematical_Questions;
import java.util.Scanner;
public class armstrong {
	public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int a=s.nextInt();
			int b,c,d=0;
			while(a>0) {
				b=a%10;
				c=b*b*b;
				d+=c;
				a=a/10;
			}
			System.out.println(d);
	}
}
