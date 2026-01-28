package Encapsulation;

public class question7 {
	private int id;
	void setter(int id) {
		this.id=id;
	}
	int getter() {
		return id;
	}
	public static void main(String[] args) {
		question7 ans=new question7();
		ans.setter(12);
		System.out.println(ans.getter());
	}
}
