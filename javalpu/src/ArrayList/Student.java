package ArrayList;

public class Student {
	int sid;
	String sname;
	//constructor to initialize
	Student(int sid,String sname){
		this.sid=sid;
		this.sname=sname;
	}
	public String toString() {
		return sid+" "+sname;
	}
}
