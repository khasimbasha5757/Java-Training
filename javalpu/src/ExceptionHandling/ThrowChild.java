package ExceptionHandling;
public class ThrowChild {
	public static void main(String[] args) {
		
		try
		{checkAge(13);	}
		catch(ThrowParent t) {
			System.out.println(t.getMessage());
		}
	}
	
	public static void checkAge(int age) throws ThrowParent{
		if(age>18) {
			System.out.println("eligible to vote");
		}
		else {
        throw new ThrowParent("age ledhura dabba fellowww");
		 }
	}
}