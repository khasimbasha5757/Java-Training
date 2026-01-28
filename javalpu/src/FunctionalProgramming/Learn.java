package FunctionalProgramming;
import java.util.*;
public class Learn {
public static void main(String[] args) {
		List<Integer> list=Arrays.asList(1,44,20,10,33,55);
//		for(Integer i:list) {
//			System.out.println(i);
//		}
//		list.forEach(n->System.out.println(n));
	//sorting the elements using lambda;
//		Collections.sort(list,(a,b)->a.compareTo(b));
//		System.out.println(list);
		//shorter way for sorting is :
		Collections.sort(list,(a,b)->a-b);
		System.out.println(list);
		
}
}
