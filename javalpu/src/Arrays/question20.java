package Arrays;
import java.util.Scanner;
public class question20 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		int last=arr[n-1];
		for(int i=n-1;i>=1;i--) {
			arr[i]=arr[i-1];
		}
		arr[0]=last;
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]);
		}
	}
	
}
