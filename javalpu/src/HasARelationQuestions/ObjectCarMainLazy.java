package HasARelationQuestions;

public class ObjectCarMainLazy {
		public static void main(String[] args) {
			Car_lazy c=new Car_lazy();
			c.getEngine().setBrand("Chotu");
			System.out.println(c.getEngine().getBrand());
			
		}
}