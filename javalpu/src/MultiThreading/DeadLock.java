package MultiThreading;

public class DeadLock {
	public void withdraw() {
		int balance=1000;
		int with=200;
		System.out.println(balance-with);
	}
	public static void main(String[] args) {
			DeadLock d=new DeadLock();
			d.withdraw();
}
}
