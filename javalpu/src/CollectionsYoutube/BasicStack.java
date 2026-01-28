package CollectionsYoutube;
import java.util.*;
public class BasicStack {
public static void main(String[] args) {
		Stack<Integer> stack=new Stack<>();
		stack.push(100);
		stack.push(120);
		stack.push(140);
		System.out.println(stack);
		stack.pop();
		System.out.println(stack.peek());
		System.out.println(stack.empty());
		System.out.println(stack);
}
}
