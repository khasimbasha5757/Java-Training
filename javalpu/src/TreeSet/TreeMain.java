package TreeSet;
import java.util.*;
public class TreeMain {
		public static void main(String[] args) {
			TreeSet<Biryani> tb=new TreeSet<>(new BiryaniComparator());
			tb.add(new Biryani("Dum biryani",200));
			tb.add(new Biryani("Chicken biryani",500));
			tb.add(new Biryani("Mutton biryani",300));
			tb.add(new Biryani("Fry biryani",300));
			tb.add(new Biryani("Hyd biryani",600));
			for(Biryani a:tb) {
				System.out.println(a);
			}
}
}