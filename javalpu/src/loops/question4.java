package loops;
import java.util.Scanner;
public class question4 {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int x=0;
		for(int i=1;i<=n;i++) {
			x+=i;
		}
		System.out.println(x);
	}
}
