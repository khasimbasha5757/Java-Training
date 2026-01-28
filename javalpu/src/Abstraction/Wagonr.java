package Abstraction;

public class Wagonr extends Car{
		void getMileage() {
			System.out.println("Wagonr mileage is 15km/ltr");
		}
		public static void main(String[] args) {
			Car c=new Wagonr();
			c.getMileage();
		}
}
