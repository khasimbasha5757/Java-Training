package operators;

public class Sixth {
		public static void main(String args[]) {
			int speedLimit=100;
			int person1_speedlimit=120;
			String drivers_service="Food_Delivery";
			int fine=2000;
			int penalty=1500;
			System.out.println((speedLimit<person1_speedlimit && drivers_service!="Emergency service provider")?("Yes he got the fine and his total amount is " +(fine+=penalty)):"HE dint got penality ");
		}
}
