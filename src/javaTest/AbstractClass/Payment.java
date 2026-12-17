package javaTest.AbstractClass;

public abstract class Payment {

	int amount;

	public Payment(int amount) {
		this.amount = amount;
	}

	abstract void processPayment();

	public void printReceipt() {
		System.out.println("Receipt amount: "+amount);
	}

}
