package com.jdc.amo;

public class Practice_A_AboutLambda {

	public static void main(String[] args) {

		afterLambda();
		beforeLambda();
	}
	
	static void afterLambda() {
		Order order = (a, b) -> {
			System.out.println("Checkout with lambda.  " + a + " , " + b);
		};
		order.checkout(4000, "kyats");
	}
	
	static void beforeLambda() {
		Order order = new Order() {
			
			@Override
			public void checkout(int a, String s) {
				System.out.println("Checkout without lambda."  + a + " , " + s);
			}
		};
		order.checkout(1,  "$");
	}

}

@FunctionalInterface
interface Order {
	String name = "no name";
	void checkout(int a, String s);
	default void show() {}
	static void doSomething() {}
}
