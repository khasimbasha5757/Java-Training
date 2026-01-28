package ExceptionTask;

public class BankAccount {
		public static void main(String[] args) {
				int balance=400;
				int withdraw=200;
				try {
					with(balance,withdraw);
				}
				catch(InsufficientBalanceException e) {
					System.out.println(e.getMessage());
				}
		}
		public static void with(int balance,int withdraw) throws InsufficientBalanceException{
			if(balance>withdraw) {
				System.out.println("We can withdraw amount");
			}
			else {
				throw new InsufficientBalanceException("no we cannot withdraw");
			}
		}		
}