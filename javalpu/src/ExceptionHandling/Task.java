package ExceptionHandling;
import java.util.Scanner;
public class Task {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	try {
		while(a==0) {
			a=s.nextInt();
		}
	}
	finally {
		System.out.println("The code has completed");
	}
}
}
