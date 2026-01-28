package Methods;
import java.util.Scanner;
public class question5 {
	public static void bill() {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		System.out.println(a+" is the bill of one product");
		int b=s.nextInt();
		System.out.println((a+=b) +" is the bill of 2 products");
	}
	public static void main(String args[]) {
		bill();
	}
}
