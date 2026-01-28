package specialQuestions;

public class Seventh {
		public static void main(String args[]) {
			int ticket_price=250;
			int age=11;
			int discount=30;
			System.out.println((age<12 || age>60)?("Eligible for discount and the price after discount is : "+(ticket_price-=ticket_price*discount/100)):("Not elegible"));
		}
}
