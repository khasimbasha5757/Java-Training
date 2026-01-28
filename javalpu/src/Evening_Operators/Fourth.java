package Evening_Operators;

public class Fourth {
	public static void main(String args[]) {
		int age=28;
		boolean smoke=false;
		boolean drink=false;
		int health_score=10;
		System.out.println(((age>=25)&&(!smoke)&&(!drink)&&(health_score>=8))?"Eligible":"Not eligible");
	}
}
