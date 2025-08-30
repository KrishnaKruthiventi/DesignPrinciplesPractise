package commandPattern;

public class RemoteControl {
	
	private Command OnCommand, OffCommand;
	
	public RemoteControl(Command onCommand, Command offCommand) {
		OnCommand = onCommand;
		OffCommand = offCommand;
	}
	
	public void lightOn() {
		OnCommand.execute();
		OffCommand.undo();
	}
	
	public void lightOff() {
		OnCommand.undo();
		OffCommand.execute();
	}
}
