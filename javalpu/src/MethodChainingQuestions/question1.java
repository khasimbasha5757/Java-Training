package MethodChainingQuestions;
//An e-commerce company is developing a shopping cart system. 
//Customers should be able to add multiple attributes such as product name, price , discount and quantity
public class question1 {
	private String ProductName;
	private int price;
	private int discount;
	private int quality;
	question1 setProductName(String ProductName) {
		this.ProductName=ProductName;
		return this;
	}
	public String getProductName() {
		return ProductName;
	}
	public  question1 setPrice(int price) {
		this.price=price;
		return this;
	}
	public int getPrice() {
		return price;
	}
	public question1 setDiscount(int discount) {
		this.discount=discount;
		return this;
	}
	public int getDiscount(){
		return discount;
	}
	public question1 setQuality(int Quality) {
		this.quality=quality;
		return this;
	}
	public int getQuality(){
		return quality;
	}
	public static void main(String[] args) {
		question1 q=new question1();
		System.out.println("This is the detailes of the product: ");
		q.setProductName("GOBI").setPrice(65).setDiscount(10).setQuality(8);
		System.out.println(q.getProductName());
		System.out.println(q.getPrice());
		System.out.println(q.getDiscount());
		System.out.println(q.getQuality());
		}
}
