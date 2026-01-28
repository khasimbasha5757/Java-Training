package FunctionalProgramming;
//import java.util.*;
//public class New{
//    String name;
//    //static method to perform square(int a);
//    public static void square(int a){
//        System.out.println(a*a);
//    }
//    // non static method accepting string 
//    void display(String s){
//        System.out.println(s);
//
//    }
//    //constructor with no arg
//    New(){
//        System.out.println("rtryuiytrttyuytryuy");
//    }
//    //constructor with argument to initialize name
//    New(String name){
//        System.out.println(name);
//    }}
//
//static class Example {
//	public static void main(String[] args) {
//		List<String> l=Arrays.asList(10,20,40);
//		l.forEach((n)->System.out.println(n));
//	}
//}
import java.util.*;
import java.util.function.Supplier;
public class Example6 {

	String name;
	//static method
	public static void square(int a) {
		System.out.println(a * a);
	}
	//non static method
	void display(int s) {
		System.out.println(s);
	}
	Example6(){
		System.out.println("hello from constructor");
	}
	Example6(String name){
		System.out.println(name);
	}
	
	public static void main(String[] args) {
		List<Integer> l = new ArrayList(Arrays.asList(20, 30, 50));
//		l.forEach(x -> System.out.println(x));
//		l.forEach(x -> square(x));
		l.forEach(Example6::square); //syntax for the method ref --> way to call static method
		//create object to call the non static method
		Example6 e = new Example6();
		l.forEach(e::display);
		
		//creating obj for no arg constructor
		Supplier<Example6> s = Example6::new;
		s.get();
		
		
	}
	
}