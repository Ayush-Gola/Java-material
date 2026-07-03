package day5;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {
	public static void main(String[]args) {
		List<String> list = Arrays.asList("Hello", "World");

		List<List<String>>usingMap = list.stream()
		    .map(word ->Arrays.asList( word.split(""))) 
		    .collect(Collectors.toList());

		List<String> usingFlatMap = list.stream()
		    .flatMap(word -> Arrays.stream(word.split(""))) 
		    .collect(Collectors.toList());
		
		System.out.println(usingMap);
		System.out.println(usingFlatMap);
	}
}
