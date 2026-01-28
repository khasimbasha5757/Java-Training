package conditionalStatements;
import java.util.Scanner;
public class question9 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int marks=s.nextInt();
			int income=s.nextInt();
			if(marks>=85 && income<=300000) {
						System.out.println("Yes the scholarship is given");
			}
			else {
				System.out.println("No");
			}
		}
}
