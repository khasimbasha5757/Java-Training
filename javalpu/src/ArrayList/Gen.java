package ArrayList;
import java.util.ArrayList;
public class Gen {
	public static void main(String[] args) {
//		ArrayList<Integer> al=new ArrayList<>();
//		for(int i=1;i<100;i++) {
//			al.add(i);
//		}
//		al.addFirst(0);
//		al.addLast(100);
//		for(int i:al)System.out.println(i);
//		ArrayList<String> sl=new ArrayList<>();
//		sl.add("Orange");
//		sl.add("Green");
//		sl.add("Yellow");
//		sl.add("Red");
//		sl.add("Blue");
//		for(String s:sl) {
//			System.out.println(s);
//		}
//		System.out.println(sl);
		ArrayList a1=new ArrayList();
		a1.add("normal");
		a1.add(12);
		a1.add('K');
		a1.add(true);
		for(Object o:a1) {
			System.out.println(o);
		}
		
		
		
	}
}