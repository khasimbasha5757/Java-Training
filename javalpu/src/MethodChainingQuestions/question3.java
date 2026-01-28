package MethodChainingQuestions;
//3. A mobile company allows customers to customize phones before purchasing by choosing 
//brand,price , color, and warranty.

public class question3 {
	private String brand;
	private int price;
	private String color;
	private int warranty;
	public String getBrand() {
		return brand;
	}
	public question3 setBrand(String brand) {
		this.brand = brand;
		return this;
	}
	public int getPrice() {
		return price;
	}
	public question3 setPrice(int price) {
		this.price = price;
		return this;
	}
	public String getColor() {
		return color;
	}
	public question3 setColor(String color) {
		this.color = color;
		return this;
	}
	public int getWarranty() {
		return warranty;
	}
	public question3 setWarranty(int warranty) {
		this.warranty = warranty;
		return this;
	}
	public static void main(String[] args) {
		question3 q=new question3();
		q.setBrand("BMW").setPrice(1890000).setColor("VIOLET").setWarranty(4);
		System.out.print("Product Detailes are : ");
		System.out.print(q.getBrand()+"  " +q.getPrice()+"  "+q.getColor()+"  "+q.getWarranty());
	}
}
