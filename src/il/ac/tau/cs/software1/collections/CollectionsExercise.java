package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// ok stream API here is not that trivial to use, but just for your amusement:
		/**
		 * return mapsList.stream()
		 * .flatMap(m -> m.entrySet().stream())
		 * .collect(Collectors.groupingBy(
		 * Map.Entry::getKey,
		 * Collectors.collectingAndThen(
		 * Collectors.flatMapping(
		 * e -> e.getValue().stream(),
		 * Collectors.groupingBy(s -> s, Collectors.counting())),
		 * counts -> counts.values().stream()
		 * .mapToInt(Long::intValue)
		 * .max()
		 * .orElse(0))));
		 */
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, List<String>> globalWithDups = new HashMap<>();
		// populate globalWithDups - essentially flattening the structure
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character c : map.keySet())
				globalWithDups.computeIfAbsent(c, k -> new ArrayList<>()).addAll(map.get(c));
		}
		// populate result by counting freqs
		for (Character c : globalWithDups.keySet()) {
			// construct base set
			var values = globalWithDups.get(c);
			Set<String> set = new HashSet<>(values);

			int count = set.stream().mapToInt(s -> Collections.frequency(values, s)).max().orElse(0); // I'm not gonna
																										// count myself
																										// lol
			result.put(c, count);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comparator = (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p));
		Collections.sort(result, comparator);
		return result;
	}
}
