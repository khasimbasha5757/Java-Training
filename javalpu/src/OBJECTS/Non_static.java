package OBJECTS;

public class Non_static {
//	int x=8;
	{
		System.out.println("This prints first.....");
	}
	Non_static(){
	System.out.println("This prints second");
}
	public static void main(String[] args) {
		Non_static n1=new Non_static();
		System.out.println("Main");
//		System.out.println(n1);
	}
}
