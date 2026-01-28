package OBJECTS;

public class This_Constructor {
	int eid;
	This_Constructor(int eid){
		this.eid=eid;
	}
	public static void main(String[] args) {
		This_Constructor a =new This_Constructor(18);
		System.out.println(a.eid);;
	}
}
