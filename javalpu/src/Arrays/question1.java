package Arrays;
import java.util.Scanner;
public class question1 {
	public static int[] print1() {
		int arr[]= {1,2,3,4,5};
		return arr;
	}
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int res[]=print1();
		for(int i=0;i<res.length;i++) {
			System.out.println(res[i]);
		}
	}
}
