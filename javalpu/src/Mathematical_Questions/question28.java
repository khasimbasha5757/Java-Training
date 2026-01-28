package Mathematical_Questions;
import java.util.Scanner;
public class question28 {
	public static int fact(int n) {
		if(n<0) {
			return -1;
		}
		if(n==0 || n==1) {
			return 1;
		}
		return n*fact(n-1);
	}
	public static int strong(int n) {
//		boolean ans=true;
		int a,res,sum=0;
		while(n>0) {
			a=n%10;
			res=fact(a);
			sum+=res;
			n=n/10;
			
		}
		return sum;
		
	}
		public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int result=strong(a);
		System.out.println(result);
		}
}
