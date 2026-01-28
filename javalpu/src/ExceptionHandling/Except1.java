package ExceptionHandling;
public class Except1 {
			public static void main(String[] args) {
						try {
							System.out.println(10/0);
						}
						catch(ArrayIndexOutOfBoundsException e) {
							System.out.println("It is getting handled");
						}
						catch(Exception e) {
							System.out.println("Handled in  parent");
						}
						finally {
							System.out.println("what happendd");
}
}
}