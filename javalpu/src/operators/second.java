package operators;

public class second {
		public static void main(String args[]) { 
			int bank=120;
			int withdraw=40;
			String account="active";
			System.out.println((bank>0 && account=="active")?("Allowing the withdrawal, and money in account after withdrawal is  " + (bank-=withdraw)): (" Denying the withdrawal as it is having zero balance and account is inactive"));
		}
}
