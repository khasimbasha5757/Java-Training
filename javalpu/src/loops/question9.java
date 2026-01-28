package loops;
import java.util.Scanner;
public class question9 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int pin=1234;
		int ans=s.nextInt();
		while(ans!=pin) {
			ans=s.nextInt();
		}
		System.out.println("It is matched");
}
}
