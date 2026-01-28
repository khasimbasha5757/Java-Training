package Mathematical_Questions;
import java.util.Scanner;
public class smallnumber {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b;
		int min=9;
		while(a>0) {
			b=a%10;
			if(b<min) {
				min=b;
			}
			a=a/10;
		}
		System.out.println(min);
	}
}
