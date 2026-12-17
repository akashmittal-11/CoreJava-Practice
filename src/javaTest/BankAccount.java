package javaTest;

public class BankAccount {
	
	private int balance = 10000;
	
	public void deposit(int amount) {
		
		if(amount>0) {
			
			System.out.println("Deposit successful");
			balance += amount;
			
		}
		
		else {
			System.out.println("Invalid amount");
		}
	}
	
	public void withdraw(int amount) {
		
		if(amount<balance) {
			System.out.println("Withdrawal successful");			
			balance -= amount;

		}
		
		else {
			System.out.println("Insufficient balance");
		}
		
	}
	
	public int getBalance() {
		return balance;
	}

	
	public static void main(String[] args) {

		BankAccount account = new BankAccount();
		int depositAmmount = 5000;
		int withdrawAmmount = 2000;
		System.out.println("Current Balance is: "+account.getBalance());
		account.deposit(depositAmmount);
		System.out.println(depositAmmount+ " " + "has been credited to your account");
		account.withdraw(withdrawAmmount);
		System.out.println(withdrawAmmount+ " " + "has been debited from your account");
		System.out.println("Final Balance is: " +account.getBalance());
		account.withdraw(20000);

	}

}

