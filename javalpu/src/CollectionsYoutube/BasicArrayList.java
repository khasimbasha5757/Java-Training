package CollectionsYoutube;
import java.util.*;
public class BasicArrayList {
public static void main(String[] args) {
	List<Integer> lis=new ArrayList<>();
	lis.add(10);
	lis.add(20);
	lis.add(30);
	lis.add(40);
	lis.add(50);
//	System.out.println(lis.get(1));
//	System.out.println(lis);
	for(int i=0;i<lis.size();i++) {
		System.out.println(lis.get(i)) ;
	}
	for(Integer ele:lis) {
		System.out.println("For each: "+ele);
	}
	Iterator b=lis.iterator();
	while(b.hasNext()) {
		System.out.println(b.next());
	}
	lis.set(2, 1000);
	System.out.println(lis.contains(1000));
	List<Integer> listall=new ArrayList<>();
	listall.addAll(lis);
	listall.remove(Integer.valueOf(100)) ;
	System.out.println(lis.get(0));
	System.out.println(listall);
}
}
