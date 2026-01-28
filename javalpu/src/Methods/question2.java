package Methods;
import java.util.Scanner;
public class question2 {
	public static void teacher(String name) {
			System.out.println(name + " is present");
	}
public static void main(String args[]) {
	Scanner s=new Scanner(System.in);
	String student=s.nextLine();
	teacher(student);
}
}
