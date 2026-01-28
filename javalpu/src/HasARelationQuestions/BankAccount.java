package HasARelationQuestions;
//4.	A BankAccount has a Customer object. 
//The customer details should be initialized immediately when an account is created.
// Classes Created are=BankAccount,Customer,BankMain
public class BankAccount {
		private int AccNo;

		public int getAccNo() {
			return AccNo;
		}

		public void setAccNo(int accNo) {
			AccNo = accNo;
		}
		private Customer c =new Customer();
		Customer getCustomer() {
			return c;
		}
}