package Abstraction;
import java.util.*;
public class Calvers1 extends AbstractCalVers1{
	int power(double d,double d1) {
		int c=(int)Math.pow(d,d1);
		return c;
	}
	int add(int a,int b) {
		return a+b;
	}
	int sub(int a,int b) {
		return a-b;
	}
	int mul(int a,int b) {
		return a*b;
	}
	public static void main(String[] args) {
		Calvers1 c1=new Calvers1();
		System.out.println(c1.power(20,2));
	}
}
