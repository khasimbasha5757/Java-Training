package CollectionsYoutube;
import java.util.*;
public class StudentHashSet {
public static void main(String[] args) {
	Set<Student> h=new HashSet<>();
	h.add(new Student(1,"Khasim"));
	h.add(new Student(3,"sim"));
	h.add(new Student(2,"asim"));
	h.add(new Student(4,"Kham"));
	Student s1=new Student(1,"Khasim");
	Student s2=new Student(1,"Khasim");
	System.out.println(s1.equals(s2));
	
	System.out.println(h);
}
}
