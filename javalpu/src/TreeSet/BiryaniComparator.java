package TreeSet;
import java.util.*;
public class BiryaniComparator implements Comparator<Biryani>{
		public int compare(Biryani b1,Biryani b2) {
			if(b1.price>b2.price ) {
				return 1;
			}
			else if(b2.price>b1.price) {
				return -1;
			}
			else {
				return b1.name.compareTo(b2.name);
			}
		}
}
