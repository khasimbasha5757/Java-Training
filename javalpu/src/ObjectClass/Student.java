package ObjectClass;

public class Student {
		int id;
		String name;
		Student(int id,String name){
			this.id=id;
			this.name=name;
			System.out.println("ID of the candidate is : "+id+" And the name is "+name);
		}
		Student(){
		}
		public String toString() {
			return id+" "+name; 
		}
		public boolean equals(Object o) {
			Student s=(Student)o;
			return this.id==s.id && this.name==s.name;
		}
		//override hashcode
//		public int hashCode() {
//			return id+name.hashCode();
//		}
		
}
