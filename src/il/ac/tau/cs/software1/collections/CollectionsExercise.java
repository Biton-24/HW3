package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counter = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			if (map == null) continue;
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character c = entry.getKey();
				if (!counter.containsKey(c)) counter.put(c, new HashMap<>());
				Map<String, Integer> c_counter = counter.get(c);
				if (entry.getValue() == null) continue;
				for (String s : entry.getValue()) {
					c_counter.put(s, c_counter.getOrDefault(s, 0) + 1);
				}
			}
		}
		
		Map<Character, Integer> result = new HashMap<>();
		for (Character c : counter.keySet()) {
			result.put(c, 0);
			for (Integer i : counter.get(c).values()) {
				result.put(c, Math.max(result.get(c), i));
			}
		}
		
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> newList = new ArrayList<>(lst);
		newList.sort(new WeirdComparator(p));
		return newList;
	}
	
	
	private static class WeirdComparator implements Comparator<Integer> {
		private int p;
		
		public WeirdComparator(int p) {
			this.p = p;
		}
		
		@Override
		public int compare(Integer a, Integer b) {
			return Double.compare(Math.cos(a % this.p), Math.cos(b % this.p));
		}
	}
}
