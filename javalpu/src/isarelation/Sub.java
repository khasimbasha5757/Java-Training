package isarelation;

class Sub extends Super{
	void nostat1(){
		System.out.println("Non static child method");
	}
	static void stat1() {
		System.out.println("Static sub method");
	}
	public static void main(String[] args) {
		
	Sub s=new Sub();
	s.nostat();
	s.stat();
	s.nostat1();
	s.stat1();
}
}
