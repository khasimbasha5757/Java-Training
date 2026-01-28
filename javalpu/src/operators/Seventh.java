package operators;

public class Seventh {
		public static void main(String args[]) {
			int quantity = 8;
			String item="fast-moving";
			String item_availability="continued";
			System.out.println((quantity<10 && (item=="fast-moving" && item_availability!="Discountinued" ))?("Reorder this stock "+(quantity+=10)):("NO need to reorder this element"));
		}
}
