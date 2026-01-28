package loops;
import java.util.Scanner;
public class question15 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int pass=123;
		
		int count=0;
		while(count<3) {
			int otp=s.nextInt();
			if(otp==pass) {
				System.out.println("correct otp");
				break;
			}
			else {
				System.out.println("Wrong otp");;
				count++;
			}
		}
		if(count==3) {
			System.out.println("Account is blocked");
		}
	}
}
