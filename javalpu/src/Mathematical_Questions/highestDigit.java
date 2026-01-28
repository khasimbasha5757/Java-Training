package Mathematical_Questions;
import java.util.Scanner;
public class highestDigit {
		public static void main(String[] args) {
			Scanner s=new Scanner(System.in);
			int a=s.nextInt();
			int max=0;
			int b,c,d;
			while(a>0) {
				b=a%10;
				if(b>max) {
					max=b;
				}
				a=a/10;
			}
			System.out.println(max);
		}
}
