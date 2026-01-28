package Mathematical_Questions;
import java.util.Scanner;
public class HappyNumber {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	int b;
	int c=0;
	while(a>0) {
		b=a%10;
		c+=b*b;
		a=a/10;
	}
	System.out.println(c);
	if(c==1) {
		System.out.println("It is a happy number");
	}
	else {
		System.out.println("It is not a happy number");
	}
}
}
