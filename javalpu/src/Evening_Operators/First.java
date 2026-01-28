package Evening_Operators;

public class First {
		public static void main(String args[]) {
			int marks=87;
			int income=250000;
			boolean Squota=true;
			boolean NCC=true;
			System.out.println((marks>=85 && income<300000 &&( Squota || NCC))?"Eligibility":"Not Eligible for scholarship" );
		}
}
