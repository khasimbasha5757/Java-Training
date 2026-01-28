package Evening_Operators;

public class Third {
		public static void main(String args[]) {
			int speed=80;
			boolean seatbelt= true;
			int fine =0;
			System.out.println(((speed>60) && (seatbelt))?"Drive safe bro but for now u have to pay bill of "+(fine+=100):"You are driving safe thank u");
		}
}
