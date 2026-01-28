package operators;

public class tenth {
		public static void main(String args[]) {
			int score=120;
			int bonus=20;
			boolean time=true;
			boolean cheats=false;
			System.out.println((score>100 && time && !cheats)?("Eligibility and the bonus is added, points after bonus is : "+(score+=bonus)):"Not elegible for bonus points");
		}
}
