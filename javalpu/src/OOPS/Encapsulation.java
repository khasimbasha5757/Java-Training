package OOPS;

public class Encapsulation {
	private int a=1927;
	public void setter(int a) {
		this.a=a;
	}
	public int getter(int a) {
		return a;
	}
	public static void main(String[] args) {
		Encapsulation e=new Encapsulation();
		System.out.println(e.a);
	}
}
