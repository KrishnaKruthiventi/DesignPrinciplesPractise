package eventSourcing;

import java.util.ArrayList;
import java.util.List;

public class EventSourcingDemo {
	public static void main(String[] args) {
		
		BankAccount acc = new BankAccount("ACC-1");
		acc.deposit(100);
		acc.withdraw(40);
		acc.deposit(10);
		
		System.out.println("Current balance = " + acc.balance);
		List<AccountEvent> eventStream = new ArrayList<>(acc.changes);
		
		BankAccount rebuilt = BankAccount.rehydrate("ACC-1", eventStream);
		System.out.println("Rebuilt balance = " + rebuilt.balance);
	}
}
