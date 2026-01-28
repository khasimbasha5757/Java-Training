package TypeCasting_NONPREMITIVE;
//UPCASTING
public class Child extends Parent{
		int b=20;
		public static void main(String[] args) {
			Child c=new Child();
			Parent p=c;
			Child c1=(Child)p;
			System.out.println(p.a);
			System.out.println(c1.a);
		}
}
