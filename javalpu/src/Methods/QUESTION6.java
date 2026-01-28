package Methods;
import java.util.Scanner;
public class QUESTION6 {
	public static void salary(int basic,int bonus) {
		System.out.println(basic + " is the basic salary");
		System.out.println((basic+bonus) + " is the overall salary");
	}
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=s.nextInt();
		salary(a,b);
	}
}
