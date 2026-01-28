package TypeCasting_NONPREMITIVE;

public class Main {
public static void main(String[] args) {
	
	Animal a=new Dog();//upcasted
	if(a instanceof Cat) {
		Cat c=(Cat)a;
		c.meow();
	}else {
		Dog d1=(Dog)a;
		d1.bark();
	}
	
}
}
