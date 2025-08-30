package strategyPattern;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LengthSort implements SortingStrategy{

	@Override
	public List<String> sort(List<String> items) {
		List<String> copy = new ArrayList<>(items);
		copy.sort(Comparator.comparingInt(String::length));
		return copy;
	}

}
