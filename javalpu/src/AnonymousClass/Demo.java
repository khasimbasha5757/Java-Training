package AnonymousClass;

public class Demo {
public static void main(String[] args) {
	Calci c=new Calci() {
	public int add(int a,int b) {
			return a+b;
		}
		public void even(int a,int b) {
			for(int i=a;i<=b;i++) {
				if(a%i==0) {
					System.out.println(i);
				}
			}
		}
	};
	c.add(100,200);
	c.even(1,10);
	
}
}
