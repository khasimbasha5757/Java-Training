package Hashsets;
import java.util.*;
public class Main {
	public static void main(String[] args) {
		LinkedHashSet<Students> stu=new LinkedHashSet<>();
		stu.add(new Students(101,"Khasim"));
		stu.add(new Students(103,"Chotu"));
		stu.add(new Students(102,"Basha"));
		List<Students> ab=new LinkedList<>(stu);
		Collections.sort(ab);
		
		Iterator b=ab.iterator();
		while(b.hasNext()) {
			System.out.println(b.next());
		}
	}
}
