package com.jdc.amo;

public class Practice_B_LambdaUsage {

	public static void main(String[] args) {

		withLambda();
		withoutLambda();
	}
	
	static void withLambda() {
		
		Producer p = () -> 30;
		System.out.println(p.produce());
		
		Consumer c = a -> System.out.println("Consumer ::: " + a);
		c.set("test");
	}
	
	static void withoutLambda() {
		Producer p = new Producer() {
			
			@Override
			public int produce() {
				return 60;
			}
		};
		System.out.println(p.produce());
	}
	
}
	
	@FunctionalInterface
	interface Producer {
		int produce();
	}
	
	interface Consumer {
		void set(String a);
	}

