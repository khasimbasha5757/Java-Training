package HasARelationQuestions;
//9.	9.A BankAccount has TransactionHistory. 
//Create transaction history only when the user views it.
//classes created are = BankAccount_lazy,Transaction_lazy,BankMain_lazy
public class BankAccount_lazy {
	private int acc;

	public int getAcc() {
		return acc;
	}

	public void setAcc(int acc) {
		this.acc = acc;
	}
	Transaction_lazy Tl;
	Transaction_lazy getTrans() {
		if(Tl==null) {
			Tl=new Transaction_lazy();
		}
		return Tl;
	}
}
