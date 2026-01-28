package Mathematical_Questions;
import java.util.Scanner;
public class primeDigitnumber {
	public static boolean prime(int a) {
		boolean isprime=true;
		if(a<2) {
			isprime=false;
		}
		for(int i=2;i*i<=a;i++) {
			if(a%i==0) {
				isprime=false;
			}
		}
		return isprime;
	}
		public static void main(String[] args) {
			Scanner s=new Scanner(System.in);
			int a=s.nextInt();
			int b;
			boolean ans=false;
			while(a>0) {
				b=a%10;
				if(prime(b)) {
					ans=true;
					System.out.println(b);
				}
				a=a/10;
			}
			System.out.println(ans);
		}
}
