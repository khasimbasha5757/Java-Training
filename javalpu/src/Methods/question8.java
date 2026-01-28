package Methods;
import java.util.*;
public class question8 {
	public static int add(int a,int b) {
		return a+b;
	}
	public static double add(double a,double b,double c) {
		return a+b+c;
	}
	public static int add(int a,int b,int c) {
		return a+b+c;
	}
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=s.nextInt();
		int c=s.nextInt();
		int res1=add(a,b);
		int res2=add(a,b,c);
		double res3=add(a,b);
		System.out.println(res1);
		System.out.println(res2);
		System.out.println(res3);
	}
}
