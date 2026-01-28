package loops;
import java.util.Scanner;
public class question13 {
		public static void main(String args[]) {
			Scanner s=new Scanner(System.in);
			int balance=1000;
			int withdraw=250;
			while(balance>0) {
				balance=balance-withdraw;
				System.out.println(balance);
		}
	}
}
