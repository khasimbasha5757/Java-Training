package ThisKeyword;

public class Student {
//	int id,marks;
//	String name;
//	Student(int id,int marks,String name){
//			this.id=id;
//			this.marks=marks;
//			this.name=name;
//		}
//	Student(){
//		
//	}
//	public static void main(String[] args) {
//		Student s=new Student(12,234,"Khasim basha");
////		s.id=12;
////		s.name="Shaik Khasim Basha";
////		s.marks=143;
//		System.out.println(s.id+s.name+s.marks);
//	}
	
	void show() {
		System.out.println("Calling this");
	}
	void display() {
		this.show();
	}
	public static void main(String[] args) {
		Student s=new Student();
		s.display();
	}
}
