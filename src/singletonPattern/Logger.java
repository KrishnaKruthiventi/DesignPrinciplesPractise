package singletonPattern;

public class Logger {
	public static Logger instance;
	
	private Logger(){
		System.out.println("Singleton instance created");
	}
	
	public static Logger getInstance() {
		if(instance == null) {
			instance = new Logger();
		}
		return instance;
	}
	
	public String message() {
		return "I am a message from Singleton";
	}
}
