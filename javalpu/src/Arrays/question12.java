package Arrays;
import java.util.Scanner;
public class question12 {
	public static void main(String args[]) {
	Scanner s=new Scanner(System.in);
	int n=s.nextInt();
	int arr[]=new int[n];
	for(int i=0;i<n;i++) {
		arr[i]=s.nextInt();
	}
	double sum=0;
	for(int i=0;i<n;i++) {
		sum+=arr[i];
	}
	double avg=sum/arr.length;
	System.out.println(avg);
	}
}
