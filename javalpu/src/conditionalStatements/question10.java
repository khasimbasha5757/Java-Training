package conditionalStatements;
import java.util.Scanner;
public class question10 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int attendance=s.nextInt();
			if(attendance<75) {
				if(attendance<60) {
					System.out.println("Heavy fine");
				}
				if(attendance <75 && attendance >60) {
					System.out.println("Light fine");
				}
			}
		}
}
