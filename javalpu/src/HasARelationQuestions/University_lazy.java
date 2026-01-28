package HasARelationQuestions;
//10.	10.A University has Courses. Courses should be created only 
//when the showCourses() method is called for a department.
// classes created are University_lazy,Courses_lazy,UniCoMain;
public class University_lazy {
		private Courses_lazy cl;
		Courses_lazy showCourses() {
			if(cl==null) {
				cl=new Courses_lazy();
			}
			return cl;
		}
}
