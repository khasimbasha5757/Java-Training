package Stack;
import java.util.*;
public class Main {
public static void main(String args[]) {
		Stack<String> s=new Stack<>();
		s.push("Khasim");
		s.push("Basha");
		s.push("Chotu");
		System.out.println(s);
		s.pop();
		System.out.println(s.peek());
		System.out.println(s.empty());
		System.out.println(s.search(100));
		System.out.println(s);
}
}
