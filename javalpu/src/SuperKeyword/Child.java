package SuperKeyword;

class Child extends Parent{
	//This is when we are using th super keyword in variable context
//	 static int x=20;
//	 void display() {
//		 System.out.println(x);
//		 System.out.println(super.x);
//	 }
//	 public static void main(String[] args) {
//		 Child c=new Child();
//		 c.display();
//	}
	
	//This is to show if the both methods are same then usage in super keyword to give the output;
//	void show() {
//		System.out.println("This is Child class");
//	}
//	void display() {
//		super.show();
//		show();
//	}
// public static void main(String[] args) {
//		Child c=new Child();
//		c.display();
//	}
	//now the constructor one
	Child(){
		super();
		System.out.println("This is in  child class");
	}
	
	public static void main(String[] args) {
		Child c=new Child();
	}
}
