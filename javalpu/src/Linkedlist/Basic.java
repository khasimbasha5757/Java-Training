package Linkedlist;
import java.util.*;
public class Basic {
		public static void main(String[] args) {
			LinkedList<Integer> list=new LinkedList<>();
				list.add(12);
				list.addFirst(12);
				list.add(120);
				list.add(140);
			LinkedList<Integer> list1=new LinkedList<>();
			list1.add(10000);
			list1.add(20000);
			list1.add(2,30);
			for(int i=0;i<list1.size();i++) {
				System.out.println(list1.get(i));
			}
			list1.addAll(list);
//			System.out.println(list1);
//			Iterator<Integer> it=list1.iterator();
//
//				while(it.hasNext()) {
//				System.out.println(it.next());
//				}
		}
}
