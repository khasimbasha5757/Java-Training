package Polymorphism;

public class Child extends Parent{
	static int a=300;
	int b=400;
		void demo() {
			super.demo();
			System.out.println("This is child class");
			System.out.println(super.a);
			System.out.println(super.b);
		}
		
	public static void main(String[] args) {
			Child c=new Child();
			c.demo();
			System.out.println(c.a);
			System.out.println(c.b);
		}
}
