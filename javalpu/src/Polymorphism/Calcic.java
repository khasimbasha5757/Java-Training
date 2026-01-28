package Polymorphism;

public class Calcic extends CalciP{
	void add() {	
		System.out.println(30+20);
	}
	public static void main(String[] args) {
			Calcic cp=new Calcic();
//			Calcic cc=(Calcic) cp;
			cp.add();
		}
}
