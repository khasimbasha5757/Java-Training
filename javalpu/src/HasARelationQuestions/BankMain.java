package HasARelationQuestions;

public class BankMain {
public static void main(String[] args) {
	BankAccount b=new BankAccount();
	b.setAccNo(11234321);
	b.getCustomer().setName("Shaik Khasim Basha");
	
	System.out.println(b.getCustomer().getName());
}
}
