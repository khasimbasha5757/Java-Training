package HasARelationQuestions;

public class SmartMain {
	public static void main(String[] args) {
		Smartphone_lazy sl=new Smartphone_lazy();
		sl.setSmartname("Iphone 14");
		sl.getSim().setName("AIRTEL");
		System.out.println("The name of the phone is : ");
		System.out.println(sl.getSmartname());
		System.out.println("And as it asked for the sim to generate if it is required then it has created and the name of the sim is : " );
		System.out.println(sl.getSim().getName());
	}
}
