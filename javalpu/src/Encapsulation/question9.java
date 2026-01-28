package Encapsulation;

public class question9 {
private int password;
void setter(int password) {
	int count=0;
	int ab=password;
	while(ab>0) {
		ab=ab/10;
		count++;
	}
	if(count==8 && count!=0) {
		this.password=password;
	}
	else {
		System.out.println(count);
		System.out.println("Any of the condition is not worked out well");
	}
}
int getter() {
	return password;
}
public static void main(String[] args) {
	question9 ans=new question9();
	ans.setter(12234513);
	System.out.println(ans.getter());
}
}