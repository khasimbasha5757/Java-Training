package Methods;
import java.util.Scanner;
public class question7 {
	public static void accept(int balance,int withdraw) {
		System.out.println("This is the balance amount "+ balance + " and this is the withdrawal amount "+ withdraw);
	}
	public static int updated(int balance,int withdraw) {
		return balance-=withdraw;
	}
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int bal=s.nextInt();
		int with=s.nextInt();
		accept(bal,with);
		int res=updated(bal,with);
		System.out.println("After withdrawal the balance is " + res);
	}
}
