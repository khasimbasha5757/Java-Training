package FunctionalProgramming;
import java.util.*;
public class StudentMain {
public static void main(String[] args) {
	List<Student> ls=new ArrayList<>();
	ls.add(new Student(101,"Priyanshu Lodu",48));
	ls.add(new Student(102,"Priyanshu gandu",99));
	ls.add(new Student(103,"lodu priya",89));
	ls.add(new Student(104,"Ladley priyanshu",35));
	ls.sort((a,b)->a.marks-b.marks);
	System.out.println(ls);
}
}
