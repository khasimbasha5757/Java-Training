package Mathematical_Questions;
import java.util.Scanner;
public class automorphicnumber {
public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=a*a;
		int count=0;
		int temp=a;
		while(temp>0) {
			count++;
			temp=temp/10;
		}
		int mul=1;
		for(int i=0;i<count;i++) {
			mul*=10;
		}
		if(b%mul==a) {
			System.out.println("Automorphic number");
		}
		else {
			System.out.println("Not an automorphic number");
		}
}
}