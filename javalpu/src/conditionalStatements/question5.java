package conditionalStatements;
import java.util.Scanner;
public class question5 {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		char a=s.next().charAt(0);
		if(a=='a' || a=='e' || a=='i' || a=='o' || a=='u' ||a=='A' || a=='E' || a=='I' || a=='O' ||a=='U') {
			System.out.println("Yes it is a vowel");
		}
		else {
			System.out.println("It is a consonant");
		}
	}
}
