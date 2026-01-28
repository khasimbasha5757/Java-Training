package Mathematical_Questions;
import java.util.Scanner;
public class question2_palindrome {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int original =a;
		int b;
		int reverse=0;
		while(a>0) {
			b=a%10;
			reverse=reverse*10+b;
			a=a/10;
		}
		System.out.println(reverse);
		
		if(original==reverse) {
			System.out.println("It is a palindrome");
		}
		else {
			System.out.println("It is not a palindrome");
		}
	}
}
