package eventSourcing;

public class MoneyWithdrawn extends AccountEvent{
	
	final int amount;
	public MoneyWithdrawn(int amount) {
		this.amount = amount;
	}

	@Override
	void apply(BankAccount account) {
		account.balance -= amount;
	}

}
