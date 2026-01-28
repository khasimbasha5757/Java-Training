package loops;
import java.util.Scanner;
public class question14 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			String ans=s.nextLine();
			do {
				System.out.println("Run");
				ans=s.nextLine();
			}
			while(!ans.equals("Logout"));
		}
}
