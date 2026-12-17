package javaTest.AbstractClass;

public class UPIPayment extends Payment {

	public UPIPayment(int amount) {
		super(amount);
	}

	@Override
	void processPayment() {
		System.out.println("UPI payment processed");

	}
	
	public static void main (String[] a) {
		Payment pay = new UPIPayment(5000);
		pay.processPayment();
		pay.printReceipt();
		Payment pay1 = new CardPayment(10000);
		pay1.processPayment();
		pay1.printReceipt();
	}

}
