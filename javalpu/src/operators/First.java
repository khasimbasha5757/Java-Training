package operators;
public class First {
	public static void main(String[] args) {
	int marks=45;
	int attendance=90;
	System.out.println((marks>=40 && attendance>75)?("Yes he is pass " + (marks+=5)): "He is Failed");
	}
}