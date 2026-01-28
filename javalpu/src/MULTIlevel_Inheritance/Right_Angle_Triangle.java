	package MULTIlevel_Inheritance;

public class Right_Angle_Triangle extends Shape {
	int height=18;
	int base=12;
	String shape="Right_Angle_Triangle";
	void display() {
		System.out.println(shape);
		System.out.println(super.type="RAT");
		System.out.println(height);
		System.out.println(base);
	}
	void area() {
		System.out.println(1/2*base*height);
	}
	public static void main(String[] args) {
		Right_Angle_Triangle rat=new Right_Angle_Triangle();
		rat.display();
	}
}
