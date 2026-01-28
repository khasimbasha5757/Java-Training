package Mathematical_Questions;
import java.util.Scanner;
public class BUZZnumber {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	int temp=a;
	temp=temp%10;
	if(temp==7 || a%7==0) {
		System.out.println("It is a buzz number");
	}
	else {
		System.out.println("It is not a buzz number");
	}
}
}
