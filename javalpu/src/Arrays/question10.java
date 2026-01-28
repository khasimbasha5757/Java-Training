package Arrays;
import java.util.Scanner;
public class question10 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		int sum1=0;
		int sum2=0;
		for(int i=0;i<n;i++) {
			if(arr[i]%2==0) {
				sum1+=arr[i];
			}
			else {
				sum2+=arr[i];
			}
		}
		System.out.println("The sum of even elements is : "+ sum1);
		System.out.println("The sum of even elements is : "+ sum2);
		System.out.println("The sum of even and odd elements is : "+ (sum1+sum2));
	}
}
