package class5;

public class Product {

	String name;
	int price;
	
	public Product() {
		this("",0);
	}

	public Product(String name, int price) {
		this.name = name;
		this.price = price;
	}



	public static void main(String[] args) {
		Product prod = new Product();
		Product prod1 = new Product("Akash",100);
		System.out.println("Name is: " + prod.name);
		System.out.println("Price is: " + prod.price);		
		System.out.println("Name is: " + prod1.name);
		System.out.println("Price is: " + prod1.price);		
		
	}

}
