package Vector;
import java.util.*;
public class Main {
		public static void main(String[] args) {
//			Vector<Integer> vector=new Vector<>();
//			vector.add(100);
//			vector.add(200);
//			vector.add(300);
//			vector.add(400);
//			vector.add(500);
//			vector.remove(4);
//			System.out.println(vector);
//			System.out.println(vector.capacity());
			List<Integer> list=new ArrayList<>();
			list.add(101);
			list.add(102);
			list.add(103);
			list.add(104);
			list.add(105);
			list.add(106);
			System.out.println(list);
			Vector<Integer> vector=new Vector<>(list);
			System.out.println(vector);
		}
}
