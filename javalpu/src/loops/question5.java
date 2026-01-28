package loops;
import java.util.Scanner;
public class question5 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int a=s.nextInt();
			int b=0;
			for(int i=0;i<=a;i++) {
				if(i%2==0) {
					b+=i;
				}
			}
			System.out.println(b);
		}
}
