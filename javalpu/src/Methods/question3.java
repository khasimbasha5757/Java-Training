package Methods;
import java.util.Scanner;
public class question3 {
	public static int total(int a,int b,int c) {
		return a+b+c;
	}
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int x=s.nextInt();
		int y=s.nextInt();
		int z=s.nextInt();
		int res=total(x,y,z);
		System.out.println(res+" is ur total marks");
	}
}
