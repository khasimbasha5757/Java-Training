package IdQuestion;
import java.util.*;
public class Main {
public static void main(String[] args) {
			TreeSet<Biryani> ts=new TreeSet<>();
			ts.add(new Biryani(1,"DumBiryani"));
			ts.add(new Biryani(5,"MuttonBiryani"));
			ts.add(new Biryani(2,"HydBiryani"));
			ts.add(new Biryani(4,"HeadBiryani"));
			ts.add(new Biryani(3,"prawnsBiryani"));
			List<Biryani> lb=new ArrayList<>(ts);
			Collections.sort(lb);
			Iterator a=lb.iterator();
			while(a.hasNext()) {
				System.out.println(a.next());
			}
}
}