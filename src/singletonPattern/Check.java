package singletonPattern;

public class Check {
	public static void main(String[] args) {
		Logger logger = Logger.getInstance();
		System.out.println(logger.message());
		
		Logger newLogger = Logger.getInstance();
		System.out.println(newLogger.message());
	}
}
