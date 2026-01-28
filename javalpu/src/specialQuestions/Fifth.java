package specialQuestions;

public class Fifth {
		public static void main(String args[]) {
			double working_days=30;
			double attendance= 26;
			System.out.println((attendance>=25)?("Eligible and attendance percentage is : "+((attendance/=working_days)*100)):("Not eligible"));
		}
}
