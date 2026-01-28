package CollectionsYoutube;

public class Student {
		int roll;
		String name;
		Student(int roll,String name){
			this.roll=roll;
			this.name=name;
		}
		public String toString() {
			return "ROll No is: "+roll+" And name is : "+name;
		}
		public boolean equals(Object o) {                                 
		   Student s=(Student) o;
		    return this.roll==s.roll && this.name==s.name;
		   }
		
}
