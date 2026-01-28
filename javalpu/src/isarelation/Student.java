package isarelation;

public class Student extends Person{
	int sid;
	Student(int sid,String name){
		super(name);
		this.sid=sid;
	}
	Student(){
	}
	public static void main(String[] args) {
		Student s=new Student();
		s.name="Gun";
		s.sid=143;
		System.out.println(s.name + s.sid);
	}
}
