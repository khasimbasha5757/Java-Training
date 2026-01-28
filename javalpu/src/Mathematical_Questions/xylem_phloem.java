package Mathematical_Questions;
import java.util.Scanner;
public class xylem_phloem {
public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int start=s.nextInt();
		int last=start%10;
		int mid=start/10;
		int a,b=0;
		while(start>=10) {
			start=start/10;
		}
		while(mid>=10) {
			a=mid%10;
			b+=a;
			mid=mid/10;
		}
		System.out.println(b);
		int sum_of_1st_last=start+last;
		System.out.println(sum_of_1st_last);
		
		if(b==sum_of_1st_last) {
			System.out.println("It is a xylem");
		}
		else {
			System.out.println("It is a phloem");
		}
}
}
