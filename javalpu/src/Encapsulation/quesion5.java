package Encapsulation;

public class quesion5 {
private int books;
void setter(int books) {
	if(books<0) {
		System.out.println("There are no books");
	}
	else {
		this.books=books;
	}
}
int getter() {
	return books;
}
	public static void main(String[] args) {
	quesion5 ans=new quesion5();
	ans.setter(1001);
	System.out.println(ans.getter());
}
}
