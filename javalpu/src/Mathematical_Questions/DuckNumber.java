package Mathematical_Questions;
import java.util.Scanner;
//42.WAJP to find given number is Duck Number or Not?
//It is a positive number that contains at least one 0 digit, but not at the beginning of the number. In other words, it must have a 0 somewhere inside or at the end, but not as the leading digit
//Ex : 1023(Duck Number)
//Ex : 9808(Duck Number)
//Ex : 0233(Not Duck Number)
//Ex : 1230(Duck Number)
public class DuckNumber {
		public static void main(String[] args) {		
			Scanner s=new Scanner(System.in);
			int a=s.nextInt();
			int temp=a;
			while(temp>=10) {
				temp=temp/10;
			}
			int first=temp;
			
			System.out.println(temp);
			//temp is the 1st digit and i got one point here 
			//another thing i have to find whether an number is having 0 in that or not except its starting digit
			boolean istrue=false;
			int x=a;
			while(x>0) {
				if(x%10==0) {
					istrue=true;
				}
				x=x/10;
			}
			if(temp!=0 && istrue) {
				System.out.println("It is a duck number");
			}
			else {
				System.out.println("It is not a duck number");
			}
		}
}
