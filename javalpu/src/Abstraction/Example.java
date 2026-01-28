package Abstraction;

public interface Example {
		int a=10;
		static void demo() {
			System.out.println(a);
		}
public static void main(String[] args) {
		System.out.println(a);
		demo();
		Example e=new Example();
		
}
}
