package strategyPattern;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AlphabeticalSort implements SortingStrategy{

	@Override
	public List<String> sort(List<String> items) {
		List<String> copy = new ArrayList<>(items);
		Collections.sort(copy);
		return copy;
	}

}
