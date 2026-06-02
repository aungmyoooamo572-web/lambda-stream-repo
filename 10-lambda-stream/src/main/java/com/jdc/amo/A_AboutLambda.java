package com.jdc.amo;

public class A_AboutLambda {

	public static void main(String[] args) {
		
		beforeLambda();
		afterLambda();
	}
	static void afterLambda() {
		Order order = (a, b) -> {
			System.out.println("Checkout with lambda.");
		};
		order.checkout(4000, "kyats");
	}
	static void beforeLambda() {
		Order order = new Order() {
			
			@Override
			public void checkout(int a, String s) {
				System.out.println("CheckOut without lambda.");
			}
		};
		order.checkout(1, "$");
	}
}


@FunctionalInterface
interface Order {
	String name = "no name";
	void checkout(int a, String s);
	default void show() {}
	static void doSomething() {}
	
}