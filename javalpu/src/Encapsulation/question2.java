package Encapsulation;
public class question2 {
	private int balance;
	private int deposit;
	void setter(int balance,int deposit) {
		if(balance<0) {
			System.out.println("The balance is in negative");
		}
		this.balance=balance;
		this.deposit=deposit;
	}
	int getter() {
		return balance+deposit;
	}
	public static void main(String[] args) {
		question2 ans=new question2();
		ans.setter(100, 200);
		System.out.println(ans.getter());
	}
	
}
