package operators;

public class Third {
		public static void main(String args[]) {
			int salary=10000;
			int rating=6;
			int experience=7;
			String Disciplinary= "NO";
			int increment=4000;
			System.out.println(((rating>4 || experience>5) && Disciplinary=="NO")?("This candidate is ready for increment and his salary after increment is "+(salary+=increment)):"The candidate is not ready for incrementing his salary");
		}
}