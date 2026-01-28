package OBJECTS;

public class Customer {
	int cid;
	String cname;
	String cadress;
	Customer(int cid){
		this.cid=cid;
	}
	Customer(int cid,String cname){
		this(cid);
		this.cname=cname;
	}
	Customer(int cid,String cname,String cadress){
		this(cid,cname);
		this.cadress=cadress;
	}
	public static void main(String[] args) {
		Customer c1=new Customer(1);
		Customer c2=new Customer(22,"Khasim");
		Customer c3=new Customer(5,"Khasim basha","Hyderabad");
		System.out.println(c1.cid);
		System.out.println(c2.cid + " "+ c2.cname);
		System.out.println(c3.cid +" "+  c3.cname+" " +c3.cadress);
	}
}
