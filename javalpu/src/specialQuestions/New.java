package specialQuestions;

public class First {
	public static void main(String args[]) {
		int sub1=45;
		int sub2=48;
		int sub3=47;
		System.out.println((sub1>=40 && sub2>=40 && sub3>=40) ? ("The student is pass as he clears all the criteria and his total marks are : " + (sub1+sub2+sub3) ):("He is fail"));
	}
}
