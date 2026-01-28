package conditionalStatements;
import java.util.Scanner;
public class Switch_Days_in_a_week {
	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		System.out.println("Today the day is : ");
		String day=s.nextLine();
		switch (day) {
		case "Sunday" :
			System.out.println("Today the breakfast is dosa");
			break;
		case "Monday" :
			System.out.println("Today the breakfast is idly");
			break;
		case "Tuesday" :
			System.out.println("Today the breakfast is vada");
			break;
		case "Wednesday" :
			System.out.println("Today the breakfast is upma");
			break;
		case "Thursday" :
			System.out.println("Today the breakfast is puri");
			break;
		case "Friday" :
			System.out.println("Today the breakfast is chapathi");
			break;
		case "Saturday" :
			System.out.println("Today the breakfast is bonda");
			break;
		default:
			System.out.println("It is Not a day");
			break;
		}
	}
}
