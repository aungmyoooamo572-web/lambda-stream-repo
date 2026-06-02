package com.jdc.amo;

import java.util.function.Function;

public class Test {
	
	public static void main(String[] args) {
		useWithoutLambda("34");
	}
	
	static void useLambda(String value) {
		Function<String, Integer> f1 = s -> Integer.parseInt(s);
		System.out.println("Integer value ::: " + f1.apply(value));
	}
	
	static void useWithoutLambda(String value) {
		Function<String, Integer> f1 = new Function<String, Integer>() {
			
			@Override
			public Integer apply(String t) {
				return Integer.parseInt(t);
			}
		};
		System.out.println("Integer value ::: " + f1.apply(value));
	}
}
	

