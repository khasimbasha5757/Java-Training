package Evening_Operators;

public class Second {
		public static void main(String args[]) {
			int bill=10000;
			int persons=4;
			int GST =18;
			int bill_after_GST=(bill-=bill*18/100);
			System.out.println(("After removing GST the bill amount is : "+(bill_after_GST)));
			System.out.println("Each person Should Pay = " + (bill_after_GST/4));
		}
}
