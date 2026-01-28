package CollectionsYoutube;
import java.util.*;
public class BasicMap {
public static void main(String[] args) {
	Map<String,Integer> map=new HashMap<>();
	map.put("One",1);
	map.put("Two",2);
	map.put("Three",3);
	map.put("Four",4);
	map.clear();            
	System.out.println(map.isEmpty());
	if(!map.containsKey(23)) {
		map.put("Twenty-Three",23);
	}
	map.putIfAbsent("two", 23);
	System.out.println(map);
}
}
