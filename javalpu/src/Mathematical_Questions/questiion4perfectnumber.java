package Mathematical_Questions;
import java.util.Scanner;
public class questiion4perfectnumber {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	int sum=0;
	for(int i=1;i<a;i++) {
		if(a%i==0) {
			sum+=i;
		}
	}
	if(a==sum) {
		System.out.println("It is a perfect number");
	}
	else {
		System.out.println("It is not a perfect number");
	}
}
}
