package ArrayList;
import java.util.*;
public class Example {
	public static void main(String[] args) {
		//Non-generic arrayList
			ArrayList al=new ArrayList();
			al.add("Shaik");
			al.add(12);
			al.add('k');
			al.add(true);
			System.out.println(al);
			ArrayList al1=new ArrayList();
			al1.add("Khasim basha");
			al1.addAll(al);
			System.out.println(al1);
			//using add(int index,collection);
			al1.add(2,al);
			System.out.println(al1);
			al1.remove(0);

			System.out.println(al1);
			al1.removeAll(al1);

			System.out.println(al1);
	}
}
