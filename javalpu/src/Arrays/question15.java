package Arrays;
import java.util.Scanner;
public class question15 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		int fre=s.nextInt();
		int count=0;
		for(int i=0;i<n;i++) {
			if(arr[i]==fre) {
				count++;
			}
		}
		System.out.println(count);
	}
}
