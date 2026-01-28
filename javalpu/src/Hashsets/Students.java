package Hashsets;

public class Students implements Comparable<Students>{
	String name;
	int roll;
	Students(int roll,String name){
		this.name=name;
		this.roll=roll;
	}
	public String toString() {
		return roll+" "+name;
	}
	public int compareTo(Students s) {
		return this.roll-s.roll;
	}
	
}
