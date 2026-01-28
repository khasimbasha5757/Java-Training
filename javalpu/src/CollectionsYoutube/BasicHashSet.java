package CollectionsYoutube;
import java.util.*;
public class BasicHashSet {
public static void main(String[] args) {
	Set<Integer> hs=new HashSet<>();
	hs.add(1220);
	hs.add(1260);
	hs.add(1280);
	hs.add(1200);
	hs.add(1200);
	hs.add(1240);
	System.out.println(hs);
	Set<Integer> hs1=new LinkedHashSet<>();
	hs1.add(1220);
	hs1.add(1260);
	hs1.add(1280);
	hs1.add(1200);
	hs1.add(1200);
	hs1.add(1240);
	System.out.println(hs1);
	Set<Integer> hs2=new TreeSet<>();
	hs2.add(1220);
	hs2.add(1260);
	hs2.add(1280);
	hs2.add(1200);
	hs2.add(1200);
	hs2.add(1240);
	System.out.println(hs2);
}
}
