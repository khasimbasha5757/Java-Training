package ArrayList;

import java.util.*;

public class nongenarray1 {
	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(130);
		a.add(148);
		a.add(120);
		a.add(192);
//		Iterator i=a.iterator();
		ListIterator b=a.listIterator(4);
		System.out.println(b.previous());
		while(b.hasPrevious()) {
			System.out.println(b.previous());
		}
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
//		System.out.println(a);
	}
}
