package Mathematical_Questions;
import java.util.Scanner;
public class EvenorODD {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int temp=a;
		while(temp>0) {
			temp=temp-2;
		}
		if(temp==0 ) {
			System.out.println("It is a even number");
		}
		else {
			System.out.println("It is an odd number");
		}
	}
}
