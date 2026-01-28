package operators;

public class Ninth {
	public static void main(String args[]) {
		int units=350;
		int tax=13;
		boolean user=true;
		System.out.println((units>300 && user)?("He should pay tax and the tax he should pay for each unit is 13 for overall 350 units he is gonna pay : "+(tax*=units) ):("He is not applicable for tax"));
	}
}
