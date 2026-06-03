package com.jdc.amo.streams;

import java.util.List;

public class E_StreamTerminal {

	public static void main(String[] args) {
		useForEachVsForEachrOdered();
	}

	static void useChecking() {
		List<Integer> list = List.of(2, 3, 4, 5, 6, 7, 8, 9, 2, 1);
		var all = list.stream().allMatch((e -> e < 10);
		
	}
static void useForEachVsForEachOrdered() {
	
	List<Integer> list = List.of(2, 3, 4, 5, 6, 7, 8, 9, 2, 1);
	
	list.stream().forEach(System.out :: println);
	list.parallelStream().forEach(System.out:: println);
	
}
}


