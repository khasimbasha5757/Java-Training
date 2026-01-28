package specialQuestions;

public class Third {
		public static void main(String args[]) {
			int age=43;
			int salary=50000;
			int credit_score=750;
			System.out.println(((age>21 && age<60) && (salary>=25000) && (credit_score>=700))?"eligible":"Not eligible");
		}
}
