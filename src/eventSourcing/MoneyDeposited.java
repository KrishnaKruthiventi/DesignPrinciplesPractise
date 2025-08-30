package eventSourcing;

public class MoneyDeposited extends AccountEvent{
	
	final int amount;
	public MoneyDeposited(int amount) {
		this.amount = amount;
	}
	
	@Override
	void apply(BankAccount account) {
		account.balance += amount;
	}

}
