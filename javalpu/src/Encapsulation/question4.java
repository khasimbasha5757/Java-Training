package Encapsulation;

public class question4 {
private int vol;
void setter(int vol) {
	if(vol>=0 && vol<=100) {
		this.vol=vol;
	}
	else {
		System.out.println("This is not under 0 and 100");
	}
}
int getter() {
	return vol;
}
public static void main(String[] args) {
	question4 ans=new question4();
	ans.setter(1001);
	System.out.println(ans.getter());
}
}
