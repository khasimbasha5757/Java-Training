package ExceptionHandling;

public class Except2 {
	public static void main(String[] args) {
				try {
					System.out.println(10/10);
					try {
						System.out.println(15/0);
					}
					catch(Exception e) {
						System.out.println("Exception..........");
					}
					finally {
						System.out.println("inner loop finally");
					}
				}
				catch(Exception e) {
					System.out.println("It is getting handled");
				}
				
				finally {
					System.out.println("outer loop finally");
}
}
}
