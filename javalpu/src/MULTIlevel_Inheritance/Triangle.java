package MULTIlevel_Inheritance;

public class Triangle extends Shape{
		String type="Triangle";
		int height=100;
		int base=120;
		void area() {
			
			System.out.println(type);
			System.out.println(super.type="tri");
			System.out.println((1/2)*base*height);
		}
		public static void main(String[] args) {
			Triangle t=new Triangle();
			t.area();
		}
}
