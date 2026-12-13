package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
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
		Map<Character, Integer> result = new HashMap<>(); //return value
		Map<Character, Map<String, Integer>> counter = new HashMap<>(); // count repeats

		for (Map<Character, Set<String>> dict : mapsList) { //go over dictioneries
    		for (Character key : dict.keySet()) { //going over the keys
        		if (!result.containsKey(key)) { //if new key, put in result
            	result.put(key, 0); //initiate count to zero
        		}
    		}
		}

		for (Map<Character, Set<String>> dict : mapsList){
			for (Character key : dict.keySet()){
				if (!counter.containsKey(key)) { //if found new key
                counter.put(key, new HashMap<>()); // add to counter
            	}
            	Set<String> strings = dict.get(key); //key value
            	for (String s : strings) { //go over values
                	if (!counter.get(key).containsKey(s)) { //if new value
                    counter.get(key).put(s, 1); //add to counter
                	}
                	else { //value in counter
                    counter.get(key).put(s, counter.get(key).get(s) + 1); //add repeat
                	}

				}
			}
		}
		for (Character key : counter.keySet()) { //going over counter
        	for (Integer count : counter.get(key).values()) { //go over key counts
            	if (count > result.get(key)) { //if found higher count
                	result.put(key, count);//update counter in result
            	}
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
		List<Integer> result = new ArrayList<>(lst); //create copy

		Comparator<Integer> comparator = new Comparator<Integer>() {
        	@Override
        	public int compare(Integer a, Integer b) {
            	return Double.compare(Math.cos(a % p), Math.cos(b % p));
        	}
    	};
    	Collections.sort(result, comparator); //sort acording to comperator
		return result;
	}
}
