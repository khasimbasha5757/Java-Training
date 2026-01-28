package Abstraction;

public class BasicCalsi extends AbstractBasicCalsi{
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
			BasicCalsi bc=new BasicCalsi();
			System.out.println(bc.add(10,20));
			System.out.println(bc.sub(20,10));
			System.out.println(bc.mul(10,20));
		}
}
