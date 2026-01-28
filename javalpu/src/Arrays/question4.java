package Arrays;
import java.util.*;
public class question4 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
				arr[i]=s.nextInt();
		}
		System.out.println("Even numbers are : ");
		for(int i=0;i<n;i++) {
			if(arr[i]%2==0) {
				System.out.println(arr[i]);
			}
		}
	}
}
