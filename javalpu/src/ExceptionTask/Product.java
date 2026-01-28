package ExceptionTask;

public class Product {
	public static void main(String[] args) {
		int stockQuantity=10;
		int buy=11;
		try {
			System.out.println(check(stockQuantity,buy));
		}
		catch(OutOfStockException o) {
			o.getMessage();
		}
	}
	public static void check(int stockQuantity,int buy) throws OutOfStockException{
		if(buy<stockQuantity) {
			System.out.println("He can buy this and remaining are : "+ (stockQuantity-buy));
		}
		else {
			throw new OutOfStockException("He cannot buy these many because products are not that many");
		}
	}
}