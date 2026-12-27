package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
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
		Map<String, Integer> counts = new HashMap<>(); // first letter is key, the rest are value from the original maps
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				for (String str : entry.getValue()) {
					counts.put(entry.getKey() + str, counts.getOrDefault(entry.getKey() + str, 0) + 1);
				}
			}
		}
		Map<Character, Integer> ans = new HashMap<>();
		for (Map.Entry<String,Integer> entry : counts.entrySet()) {
			Integer prev = ans.getOrDefault(entry.getKey().charAt(0),0);
			ans.put(entry.getKey().charAt(0), (prev > entry.getValue() ? prev : entry.getValue()));
		}
		return ans;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator<Integer> WeirdComparator = new Comparator<Integer>(){
			public int compare(Integer x, Integer y) {
				double xv = Math.cos(x % p);
				double yv = Math.cos(y % p);
				if (xv < yv) {
					return -1;
				}
				if (xv > yv) {
					return  1;
				}
				return 0;
			}	
		};
		List<Integer> L = new ArrayList<>();
		L = (ArrayList<Integer>)((ArrayList<Integer>)lst).clone();
		Collections.sort(L,WeirdComparator);
		return L;
	}
}
