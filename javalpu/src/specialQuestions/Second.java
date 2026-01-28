package specialQuestions;

public class Second {
		public static void main(String args[]) {
			int disccount=20;
			int cart_value=4500;
			boolean user=true;
			System.out.println((cart_value>3000 && user)?("Discount is applicable and price after discount is "+(cart_value-=cart_value*20/100)):("Discount not applicable"));
		}
}
