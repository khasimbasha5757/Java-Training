package FunctionalProgramming;

public class MainLambda {
public static void main(String[] args) {
//	Lambda l=()->System.out.println("hello");
//	l.add();
//	Lambda l=()->"Hai....!";
//	System.out.println(l.demo());
//	Lambda l=(x)->System.out.println(x);
//	l.test(5);
//	Lambda l=(x)->x*x;
//	System.out.println(l.test(1233));
	Lambda l=(x)->x%2==0;
	System.out.println(l.even(12));
}
}