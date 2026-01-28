package Arrays;
import java.util.Scanner;
public class question18 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		System.out.println("Give me the number i will give u the index : ");
		int num=s.nextInt();
		for(int i=0;i<n;i++) {
			if(arr[i]==num) {
				System.out.println((i+1) + " is the index of that number");
			}
		}
	}
}
