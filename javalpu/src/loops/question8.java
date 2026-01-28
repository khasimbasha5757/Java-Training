package loops;
import java.util.Scanner;
public class question8 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int n=s.nextInt();
			for(int i=0;i<n;i++) {
				if(i<=100) {
					System.out.println(i + " ");
				}
				else {
					System.out.println("It should stop now");
					break;
				}
			}
		}
}
