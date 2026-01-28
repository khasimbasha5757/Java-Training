package Static;

public class Static_Initializers {
	static int a=10;
	
	static {
		System.out.println("From SIB-1");
	}
	public static void main(String[] args) {
		System.out.println(a);	
		System.out.println("From main...!");
		}
	static {
		System.out.println("From SIB-2");
	}
}
