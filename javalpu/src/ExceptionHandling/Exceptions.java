package ExceptionHandling;
public class Exceptions {
public static void main(String[] args) {
	int a=10;
	try {
		System.out.println(10/0);
,	}
	catch(Throwable e) {
		e.printStackTrace();
	}
	finally {
		System.out.println("done done");
	}
}
}