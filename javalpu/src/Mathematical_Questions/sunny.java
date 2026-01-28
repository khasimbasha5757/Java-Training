package Mathematical_Questions;
import java.util.Scanner;
public class sunny {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=a+1;
		boolean sunny=false;
		for(int i=1;i<b;i++) {
			for(int j=1;j<b;j++) {
				if(i*j==b && i==j) {
					sunny=true;
					System.out.println("The square root of "+ b + " is "+i);
				}
			}
		}
		if(!sunny) {
			System.out.println("It is not a sunny number");
		}
	}
}
