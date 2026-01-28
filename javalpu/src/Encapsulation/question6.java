package Encapsulation;

public class question6 {
private int age;
void setter(int age) {
	if(age>5 && age<=25) {
			this.age=age;
	}
	else {
		System.out.println("The age is above 25 or less than 5");
	}
}
int getter() {
	return age;
}
public static void main(String[] args) {
	question6 ans=new question6();
	ans.setter(24);
	System.out.println(ans.getter());
}
}
