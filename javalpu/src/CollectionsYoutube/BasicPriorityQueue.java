package CollectionsYoutube;
import java.util.*;
public class BasicPriorityQueue {
public static void main(String[] args) {
	PriorityQueue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder());
	pq.offer(100);
	pq.offer(20);
	pq.offer(130);
	System.out.println(pq);
//	pq.poll();
	
	System.out.println(pq);
	System.out.println("Top Element is : "+ pq.poll());
	System.out.println(pq);
}
}
