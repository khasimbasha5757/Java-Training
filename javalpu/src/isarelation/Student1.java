package isarelation;

public class Student1 extends Person1 {
	static String name="Dinga";
	int price=100;
	Student s=new Student();
	void display() {
		System.out.println(name);
		System.out.println(super.name);
		System.out.println(price);
		System.out.println(super.price);
	}
public static void main(String[] args) {
	Student1 s=new Student1();
	s.display();
}
}
