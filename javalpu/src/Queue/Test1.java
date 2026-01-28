package Queue;
import java.util.*;
public class Test1 {
		public static void main(String[] args) {
			Queue q=new LinkedList();
			q.add(100);
			q.add(150);
			q.offer(200);
			System.out.println(q.poll());//print and removes the top element from the queue;
			System.out.println(q.peek());
			System.out.println(q.element());
			System.out.println(q.contains(200));
			System.out.println(q);
		}
}
