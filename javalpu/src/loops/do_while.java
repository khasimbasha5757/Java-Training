package loops;
import java.util.Scanner;
public class do_while {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
		char c;
		do {
			System.out.println("Welcome");
			System.out.println("Give me an alphabet if it is correct ill give welcome message orelse no : ");
			 c=s.next().charAt(0);
		}
		while(c=='y');
	}
}
