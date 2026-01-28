package HasARelationQuestions;
//classes used are =Car,Engine,
public class Car {
	private String name;
	private int price;
	void setName(String name) {
		this.name=name;
	}
	String getName() {
		return name;
	}
	void setPrice() {
		this.price=price;
	}
	int getPrice() {
		return price;
	}
	Engine e=new Engine();
	Engine getEngine() {
		return e;
	}
	
}
