package commandPattern;

public class Check {
	public static void main(String[] args) {
		Light light = new Light();
		LightOnCommand lightOn = new LightOnCommand(light);
		LightOffCommand lightOff = new LightOffCommand(light);
		RemoteControl remote = new RemoteControl(lightOn, lightOff);
		
		remote.lightOn();
		remote.lightOff();
	}
}
