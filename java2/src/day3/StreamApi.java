package day3;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApi {
	public static void main(String[]args) {
		List<Integer>nums=Arrays.asList(2,6,4,1,3,1,2);
		
		//filter method---
		List<Integer>postiveNo=nums.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(postiveNo);
		
		//map method---
		List<Integer>squares=nums.stream().map(n->n*n).collect(Collectors.toList());
		System.out.println(squares);
		
		//sort method---
		List<Integer>sortedList=nums.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedList);
		
		//distinct method---
		List<Integer>dis=nums.stream().distinct().collect(Collectors.toList());
		System.out.println(dis);
		
		//forEach method---
		nums.stream().forEach(n->System.out.print(n+" "));
		
		
	}
}
