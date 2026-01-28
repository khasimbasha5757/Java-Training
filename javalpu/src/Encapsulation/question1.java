package Encapsulation;

public class question1 {
		//seter-getter
	private int marks=100;
	void setter(int marks) {
		this.marks=marks;
	}
	int getter(int marks) {
		return marks;
	}
	public static void main(String[] args) {
		question1 ans=new question1();
		System.out.println("Marks of the student is  : " + ans.marks);
	}
}
