package ComparablePractice;
import java.util.*;
public class StudentMain {
public static void main(String[] args) {
	List<Student> l=new ArrayList<>();
	l.add(new Student(1,"Khasim",89));
	l.add(new Student(2,"Shoiab",69));
	l.add(new Student(3,"asif",59));
	l.add(new Student(4,"Priyanshu",39));
	l.add(new Student(5,"aravind",49));
	Collections.sort(l);
	Iterator i=l.iterator();
	while(i.hasNext()) {
		System.out.println(i.next());
	}
}
}
