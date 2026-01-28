package loops;
import java.util.Scanner;
public class question10 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int a=s.nextInt();
			while(a<0) {
				a=s.nextInt();
			}
		}
}
