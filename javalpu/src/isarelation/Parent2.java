package isarelation;



public class Parent2 {
	int a=14;
	void demo() {
		System.out.println("From parent.....");
	}
}
class Child2 extends Parent1{
public static void main(String[] args) {
	Child2 c=new Child2();
	System.out.println(c.a);
	c.demo();
}
}
