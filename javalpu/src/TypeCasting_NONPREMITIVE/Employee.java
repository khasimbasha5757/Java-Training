package TypeCasting_NONPREMITIVE;
//it is a child class in downcasting  
public class Employee extends Person{
	int b=200;
	public static void main(String[] args) {
		Person p=new Person();
		Employee e=p;
		System.out.println(p.a);
	}
}
