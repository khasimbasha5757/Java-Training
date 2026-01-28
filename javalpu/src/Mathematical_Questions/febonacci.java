package Mathematical_Questions;
import java.util.*;
public class febonacci {
		public static int febo(int a) {
			if(a==0) return 0;
			if(a==1) return 1;
			return febo(a-1)+febo(a-2);
		}
public static void main(String[] args) {
			Scanner s=new Scanner(System.in);
			int a=s.nextInt();
			for(int i=0;i<a;i++) {
				System.out.println(febo(i)+ " ");
			}
			
}
}