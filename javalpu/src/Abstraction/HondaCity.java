package Abstraction;

public class HondaCity extends Car{
	void getMileage() {
		System.out.println("HondaCity mileage is 25km/ltr");
	}
	public static void main(String[] args) {
		Car c=new HondaCity();
		c.getMileage();
	}

}
