package loops;
import java.util.Scanner;
public class question1 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int a=s.nextInt();
			for(int i=1;i<11;i++) {
				System.out.println(a + " * " + i+" = " + (a*i));
			}
		}
}
