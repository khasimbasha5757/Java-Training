package ObjectClass;

public class MainDriver {
public static void main(String[] args) {
		Student s1=new Student(1,"Shaik");
		Student s2=new Student(1,"Shaik");
		System.out.println(s1.equals(s2));
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.hashCode()==s2.hashCode());
		System.out.println(s1.getClass());
//		System.out.println(s);
//		s.toString();
//		Student s1=new Student();
//		s1.id=2;
//		s1.name="OG";
//		System.out.println(s1.id+" "o +s1.name);
}
}