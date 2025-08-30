package strategyPattern;

public class Check {
	public static void main(String[] args) {
		DataManager dm = new DataManager();
		dm.add("Banana");
		dm.add("Apple");
		dm.add("Mango");
		dm.add("Kiwi");
		
		dm.setStrategy(new AlphabeticalSort());
		dm.sort();
		System.out.println("Alphabetical: " + dm.getItems());
		
		dm.setStrategy(new LengthSort());
		dm.sort();
		System.out.println("By length: " + dm.getItems());
	}
}
