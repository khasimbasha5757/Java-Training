package HAS_A_Relation;

public class MainDriver {
public static void main(String[] args) {
	Car c=new Car();
	c.getEngine().setHp(1200);
	System.out.println(c.getEngine().getHp());
}
}