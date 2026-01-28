package loops;
import java.util.Scanner;
public class question11 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			String sel=s.nextLine();
			do {
				System.out.println("MENU");
				sel=s.nextLine();
			}
			while(!sel.equals("exit"));
		}
}
