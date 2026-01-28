package conditionalStatements;
import java.util.Scanner;
public class question13 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int marks=s.nextInt();
			boolean sportsQuota=true;
			if(marks>=90 && sportsQuota) {
				System.out.println("Tier-1 seat");
			}
			if(marks>=90 && !sportsQuota) {
				System.out.println("Tier-2 seat");
			}
			if(marks>=75) {
				System.out.println("Tier-3 seat");
			}
			else {
				System.out.println("Rejected");
			}
		}
}
