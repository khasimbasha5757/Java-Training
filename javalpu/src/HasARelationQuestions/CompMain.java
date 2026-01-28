package HasARelationQuestions;

public class CompMain {
	public static void main(String[] args) {

		Computer com=new Computer();
		com.setName("Lenovo");
		com.c.setBrand("NVIDIA");
		com.r.setMemory(512);
		System.out.print("The all details of the computer is : ");
		System.out.println(com.getName()+" "+com.c.getBrand()+" "+ com.r.getMemory());
	}
	
}
