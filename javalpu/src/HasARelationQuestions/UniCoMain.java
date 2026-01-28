package HasARelationQuestions;

public class UniCoMain {
public static void main(String[] args) {
		University_lazy uni=new University_lazy();
		uni.showCourses().setName("CSE");
		System.out.println(uni.showCourses().getName());
}
}
