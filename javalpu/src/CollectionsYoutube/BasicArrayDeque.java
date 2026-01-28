package CollectionsYoutube;
import java.util.*;
public class BasicArrayDeque {
	public static void main(String[] args) {
		ArrayDeque<Integer> adq=new ArrayDeque<>();
		adq.offer(100);
		adq.offerFirst(120);
		adq.offerLast(140);

		System.out.println(adq.peek());
		System.out.println(adq.peekLast());

		System.out.println(adq.peekFirst());
		System.out.println(adq);
	}
}
