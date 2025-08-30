package strategyPattern;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DataManager {
	private List<String> items = new ArrayList<>();
	private SortingStrategy strategy;
	
	public void setStrategy(SortingStrategy strategy) {
		this.strategy = strategy;
	}
	
	public void add(String s) {
		items.add(s);
	}
	
	public void remove(String s) {
		items.remove(s);
	}
	
	public void sort() {
		if(strategy == null) {
			System.out.println("No Strategy set");
			return;
		}
		items = strategy.sort(items);
	}
	
	public List<String> getItems(){
		return Collections.unmodifiableList(items);
	}
}
