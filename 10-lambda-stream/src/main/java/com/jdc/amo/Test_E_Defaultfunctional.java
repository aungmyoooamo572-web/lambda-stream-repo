package com.jdc.amo;

import java.util.function.BiFunction;
import java.util.function.Function;

public class Test_E_Defaultfunctional {

	public static void main(String[] args) {
		useFunction(5);
	}
	
	static void useFunction(int value) {
		Function<Integer, Integer> f = x -> x + 3;
		Function<Integer, Integer> f1 = x -> x * x;
		Function<Integer, Integer> combine = f.andThen(f1);
		System.out.println("Use AndThen :: " + combine.apply(value));
		
		Function<String, Integer> r = Integer :: parseInt;
		System.out.println(r.apply("34"));
		
		BiFunction<Integer, Integer, String> b = (x, y) -> "Result : " + (x + y);
		System.out.println(b.apply(20, 40));
	}
}
