package Methods;
import java.util.Scanner;
public class question4 {
	public static void add(int a,int b) {
		
		System.out.println(a+=b);
	}
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int balance=s.nextInt();
		int deposit=s.nextInt();
		add(balance,deposit);
	}
}
