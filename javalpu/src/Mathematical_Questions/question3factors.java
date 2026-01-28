package Mathematical_Questions;
import java.util.Scanner;
public class question3factors {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int sum=0;
		int product=1;
		for(int i=1;i<=a;i++) {
			if(a%i==0) {
				sum+=i;
			}
		}
		System.out.println("sum of the factors is : "+ sum);
		
		for(int i=1;i<=a;i++) {
			if(a%i==0) {
				product*=i;
			}
		}
		System.out.println("Product of the factors is : " + product);
	}
}
