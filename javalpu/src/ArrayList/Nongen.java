package ArrayList;

import java.util.ArrayList;

public class Nongen {
	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add("shaik");
		al.add(" Khasim");
		al.add("Basha");
		Student s=new Student(1,"Ch");
		al.add(s.toString());
		System.out.println(al);
	}
}
