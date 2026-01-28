package ArrayList;
import java.util.ArrayList;
public class Example2 {
	public static void main(String[] args) {
//		ArrayList<Student> al=new ArrayList<>();
//		al.add(new Student(101,"Khasim"));
//		al.add(new Student(102,"Shaik"));
//		al.add(new Student(103,"Basha"));
//		System.out.println(al);
		ArrayList al1=new ArrayList();
		al1.add("Khasim");
		al1.add(10);
		al1.add('B');
		al1.add(100);
		al1.add('B');
		System.out.println(al1);
		System.out.println(al1.contains(10));
		System.out.println(al1.indexOf(10));
		System.out.println(al1.lastIndexOf('B'));
		System.out.println(al1.get(1));
	}
}
