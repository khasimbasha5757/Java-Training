package Encapsulation;

public class question8 {
private int withdrawal;
private int balance;
void setter(int withdrawal,int balance) {
	if(balance>15000 && withdrawal>0) {
		this.withdrawal=withdrawal;
		this.balance=balance;
	}
	else {
		System.out.println("Any one of the condition is false");
	}
}
int getter() {
	return balance-withdrawal;
}
public static void main(String[] args) {
	question8 ans=new question8();
	ans.setter(2000,20000);
	System.out.println(ans.getter());
}
}
