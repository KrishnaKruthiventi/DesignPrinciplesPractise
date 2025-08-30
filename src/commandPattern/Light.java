package commandPattern;

public class Light{
	private boolean on;
	
	public void on() {
		on = true;
		System.out.println("Light is on");
	}
	
	public void off() {
		on = false;
		System.out.println("Light is off");
	}
	
	public boolean state() {
		return on;
	}
}
