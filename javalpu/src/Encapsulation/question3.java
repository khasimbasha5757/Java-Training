package Encapsulation;

public class question3 {
private int salary;
void setter(int salary) {
	if(salary>0) {
		this.salary=salary;
	}
	else {
		System.out.println("The salary is in negative integer");
	}
}
int getter() {
	return salary;
}
public static void main(String[] args) {
	question3 ans=new question3();
	ans.setter(-12);
	System.out.println(ans.getter());
}
}
