package com.jdc.amo.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class B_StreamCreation {

	public static void main(String[] args) {
//		useCollectionOrArray();
//		useRange();
//		useIterate();
//		useGenerate();
//		useFactory();
		useBuilder();
		
	}
	
	static void useBuilder() {
		Stream.builder()
		.add("a")
		.add("b")
		.build().forEach(System.out:: print);;
	}
	
	static void useFactory() {
		var stream = Stream.of(1,2,3).mapToInt(i -> i).sum();
		System.out.println("Stream :: " + stream);
		
		var intStream = IntStream.of(2,3,4).sum();
		System.out.println("IntStream :: " + intStream);
	}
	
	static void useGenerate() {
		final Random rand = new Random();	// Effecively Final, caus use in lambda
		
		int res = IntStream.generate(() -> rand.nextInt(6)).findFirst().getAsInt();
		System.out.println("Random value :: " + res);
	}
	
	static void useIterate() {
		
		Stream.iterate("a ", x -> x).limit(5).forEach(System.out:: print);
		System.out.println();
		
		var i = DoubleStream.iterate(1,  x -> x + 1).limit(5).sum();
		System.out.println("Double Stream 1 to 5 : " + i);
		
//		out value => 1 (init value), 2 4 = 7
		var l = LongStream.iterate(1, x -> x * 2).limit(3).sum();
		System.out.println("Long Stream 1 to 3 :: " + l);
		
//		var i = Stream.iterate(1, x -> x + 1).limit(5).mapToInt(a -> a).sum();
//		System.out.println("Stream 1 to 5 : " + i);
	}
	static void useRange() {
		var i = IntStream.range(1, 10).sum();
		System.out.println("IntStream :: " + i);
		
		var l = LongStream.rangeClosed(1, 10).sum();
		System.out.println("LongStream ::" + l);
	}
	static void useCollectionOrArray() {
		List<String> list = List.of("1", "2", "3", "4", "5", "6", "7", "8", "9");
		String[] array = {"1", "2", "3", "4", "5", "6", "7", "8", "9"};
		
		var listRes = list.stream().mapToInt(Integer :: parseInt).sum();
		System.out.println("List result :: " + listRes);
		
		var arrayRes = Arrays.stream(array)
				.mapToInt(Integer :: parseInt)
				.sum();
		
		System.out.println("Array result :: " + arrayRes);
	}
}
