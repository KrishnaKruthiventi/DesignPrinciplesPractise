package eventSourcing;

import java.util.Date;
import java.util.UUID;

public abstract class AccountEvent {
	final UUID id = UUID.randomUUID();
	final Date occuredOn = new Date();
	abstract void apply(BankAccount account);
}
