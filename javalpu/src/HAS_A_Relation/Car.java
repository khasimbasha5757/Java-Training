package HAS_A_Relation;

public class Car {
	private String brand;
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	//storing engine ref inside car as a property;
	//early instantiation - intitializer;
	private Engine e=new Engine();
	//getter method to return engine reference;
		public Engine getEngine() {
			return e;
		}
}