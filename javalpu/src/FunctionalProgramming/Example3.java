package FunctionalProgramming;
import java.util.*;
public class Example3 {
		public static void main(String[] args) {
//		HashMap<Integer,String> map=new HashMap<>();
//		map.put(101,"Dingiluuu");
//		map.put(102,"Tringiluuu");
//		map.put(103, "Chingilu");
//		map.forEach((k,v)->System.out.println(k+","+v));
//		List<Integer> l=new ArrayList(Arrays.asList(10,22,13,14,26));
//		l.add(111);
//		l.sort((a,b)->a-b);
//		l.replaceAll((a)->a%2==0?a=0:a);
//		System.out.println(l);
		List<String> l=new ArrayList(Arrays.asList("apple","Banana","Sugar","Orange"));
//		l.replaceAll((a)->a.toUpperCase());
		l.replaceAll((a)->a.length()>4?a.substring(0,4):a);
		l.replaceAll((b)->b.replace('a', '*'));
		System.out.println(l);
		}
}
