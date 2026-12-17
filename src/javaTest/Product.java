package javaTest;

public class Product {
	
	int productId;
	String productName; 
	double price;
	
	public Product(int productId, String productName, double price) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	}
	
	public void displayProduct(int id) {
		System.out.println("Product " + id+ ": " +productId+", "+productName+", "+price);
	}

	public static void main(String[] args) {
		Product pro = new Product(101, "iPhone", 50000.00);
		pro.displayProduct(1);
		Product pro1 = new Product(102, "Samsung", 40000.00);
		pro1.displayProduct(2);
		
	}

}



