package ComparablePractice;

public class Student implements Comparable<Student>{
	int id,marks;
	String name;
	Student(int id,String name,int marks){
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	public String toString() {
		return id+" "+name+" "+marks;
	}
	public int compareTo(Student s) {
		return this.marks-s.marks;
	}
}
