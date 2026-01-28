package Arrays;
import java.util.Scanner;
public class question7 {
	public static int even() {
		int arr[]= {1,2,3,4,5,6,7,8,9,10};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i] %2==0) {
				count++;
			}
		}
		return count;
	}
	public static int odd() {
		int arr[]= {1,2,3,4,5,6,7};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i] %2!=0) {
				count++;
			}
		}
		return count;
	}
	
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		int res1=even();
		int res2=odd();
		System.out.println("No of even numbers int the array are : " + res1);		
		System.out.println("No of odd numbers in the array are : "+res2);
	}
}
