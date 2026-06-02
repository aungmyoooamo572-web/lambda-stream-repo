package com.jdc.amo;

import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import com.jdc.amo.B_LambdaUsage.Consumer;

public class Test2 {

	public static void main(String[] args) {
		
		useConsumer(23, 70);
	}
	
	static void useSupplier() {
		Supplier<Integer> s = () -> 30;
		System.out.println(s.get());
	}
	
	static void usePredicate() {
		Predicate<Integer> p = a -> a < 0;
		System.out.println(p.test(-1));
		
		BiPredicate<Integer, Integer> bp = (a,b) -> a%b == 0;
		System.out.println(bp.test(10, 20));
		
	}
	
	static void useOperator() {
		UnaryOperator<String> o = a -> "use" + a;
		System.out.println(o.apply("unary"));
		
		BinaryOperator<String> b = (x, y) -> "Use : " + x + y;
		System.out.println(b.apply("binary", " operator"));
	}
	
	static void useFunction() {
		Function<String, Integer> f = x -> Integer.parseInt(x);
		System.out.println(f.apply("34"));
		Function<String, Integer> r = Integer :: parseInt;
		System.out.println(r.apply("78"));
		
	}
	
	static void useConsumer(int a, int b) {
		
		Consumer<Integer> c1 = x -> syso
		BiConsumer<Integer, Integer> c3 = (x,y) -> System.out.println("Use biconsumer ::: "+ (x + y));
		c2.accept(a, b);
		
	}
}

