package operators;

public class Fifth {
		public static void main(String args[]) {
			String student="Physically-Challenged";
			int attendance = 48;
			int time=40;
			System.out.println((student=="Physically-Challenged" || attendance<60)?("Extra time is given, no of minutes after the approval of extra time is  : "+(time+=20)+" minutes"):"No the extra time is not given for the candidate");
		}
}
