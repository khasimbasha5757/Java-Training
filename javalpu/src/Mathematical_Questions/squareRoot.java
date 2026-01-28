package Mathematical_Questions;
import java.util.Scanner;
public class squareRoot {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	boolean sqrt=false;
	for(int i=1;i<a;i++) {
		for(int j=1;j<a;j++) {
			if(i*j==a && i==j) {
				sqrt=true;
				System.out.println("square root of this number is " + i);
			}
		}
	}
	if(!sqrt) {
		System.out.println("This number has no sqrt in integers");
	}
}
}
