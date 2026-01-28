package MultiThreading;

import java.util.*;
class Example1{
	private List<Integer> l=new ArrayList<>();
	public void setList(List<Integer> l) {
		this.l=l;
	}
	public List<Integer> getist(){
		return l;
	}
	public void addElement(int x) {
		l.add(x);
	}
	public static void main(String[] args) {
		Example1 obj=new Example1();
		obj.addElement(100);
		obj.addElement(120);
		System.out.println(obj.getist());
		List <Integer> newList=new ArrayList<>();
		newList.add(100);
		newList.add(200);
		obj.setList(newList);
		System.out.println(obj.getist());
	}
}
