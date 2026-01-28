package Methods;

class Constructor{
	Constructor(){
		System.out.println("It is inside the constructor....");
	}
	public static void main(String[] args) {
		System.out.println("It is inside the Main");
		Constructor c=new Constructor();
		System.out.println("Main ends");
	}
}
