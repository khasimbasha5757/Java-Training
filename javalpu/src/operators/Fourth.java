package operators;

public class Fourth {
	public static void main(String args[]) {
		int amount=3000;
		String user1="Premium-member";
		int no_of_times_user1_shopped= 3;
		System.out.println((amount>2000 && (user1=="Premium-member" || no_of_times_user1_shopped>1))?("He is applicable for the discount and the amount after discount is " + (amount-=400)):"He is not applicable for the discount" );
	}
}
