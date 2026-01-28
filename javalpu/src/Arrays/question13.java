package Arrays;
import java.util.Scanner;
public class question13 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		System.out.println("Give me the number to be searched : ");
		int key=s.nextInt();
		boolean found=false;
		for(int i=0;i<n;i++) {
			if(arr[i]==key) {
				found=true;
				break;
			}
		}
		if(found) {
			System.out.println("It is present");
		}
		else {
			System.out.println("It is not present");
		}
}
}
