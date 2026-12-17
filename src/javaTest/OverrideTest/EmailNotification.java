package javaTest.OverrideTest;

public class EmailNotification extends Notification {

	@Override
	public void sendNotification() {
		System.out.println("Sending email notification");
	}
	
	public static void main(String[] args) {

		EmailNotification email = new EmailNotification();
		email.sendNotification();
	}
}
