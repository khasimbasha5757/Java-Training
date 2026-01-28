package Abstraction;
import java.util.*;
public class CalVers2 extends AbstractCalVers2{
	int add(int a,int b) {
		return a+b;
	}
	int sub(int a,int b) {
		return a-b;
	}
	int mul(int a,int b) {
		return a*b;
	}
	int square(double d) {
		return (int)Math.pow(d,2);
	}
	public static void main(String[] args) {
		AbstractCalVers2 cv2=new CalVers2();
		System.out.println(cv2.add(100,200));
		System.out.println(cv2.square(12));
	}
}
