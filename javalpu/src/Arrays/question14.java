package Arrays;
import java.util.Scanner;
public class question14 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		int index=0;
		for(int i=0;i<n;i++) {
			if(arr[i]!=0) {
				arr[index++]=arr[i];
			}
		}
		while(index<n) {
			arr[index++]=0;
		}
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]);
		}
	}
}