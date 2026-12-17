package javaTest.OverrideTest;

public class SMSNotifications extends Notification {

	@Override
	public void sendNotification() {
		System.out.println("Sending SMS notification");
	}

	public static void main(String[] args) {

		SMSNotifications sms = new SMSNotifications();
		sms.sendNotification();
	}
}
