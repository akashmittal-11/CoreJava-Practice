package javaTest.AbstractClass;

public class CardPayment extends Payment {

	public CardPayment(int amount) {
		super(amount);
	}

	@Override
	void processPayment() {
		System.out.println("Card payment processed");
	}

}
