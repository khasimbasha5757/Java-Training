package loops;
import java.util.Scanner;
public class question12 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int total=0;
			for(int i=0;i<5;i++) {
				int a=s.nextInt();
				total+=a;
			}
			System.out.println(total);
		}
}
