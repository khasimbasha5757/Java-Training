package HasARelationQuestions;

public class BankMain_lazy {
public static void main(String[] args) {
	BankAccount_lazy ba=new BankAccount_lazy();
	ba.setAcc(4432234);
	ba.getTrans().setHistory("40000 - 20000 - 4000 + 20000");
	System.out.println("Account number of the candidate is : "+ ba.getAcc());
	System.out.println("Transaction history of the same candidate is : "+ ba.Tl.getHistory());
}
}
