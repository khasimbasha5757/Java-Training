package Is_A_RelationQuestions;

public class Student extends Person{
	int rollnumber=12;
	int marks=80;
	public static void main(String[] args) {
			Student s=new Student();
			s.name="Khasim Basha";
			s.age=21;
			
			System.out.println(s.name);
			System.out.println(s.age);
			System.out.println(s.rollnumber);
			System.out.println(s.marks);
	}
}
