package Encapsulation;
public class Marker {
		private int price;
		private String color;
		public Marker setPrice(int price) {
			this.price=price;
			return this;
		}
		public Marker setColor(String color) {
			this.color=color;
			return this;
		}
		int getPrice() {
			return price;
		}
		String getColor() {
			return color;
		
		}
	public static void main(String[] args) {
		Marker m=new Marker();
		m.setPrice(120).setColor("Blue");
		int n=m.getPrice();
		String s=m.getColor();
		System.out.println(n);
		System.out.println(s);
//		System.out.println(m);
//		m.price=192;
//		m.color="Blue";
//		System.out.println(m.price +" "+ m.color);
//		
}
}