package com.jdc.amo;

public class Practice_C_MethodReference {
	
	public void sayHello() {
		System.out.println("Using this constructor");
	}

	public static void main(String[] args) {

		useLambda();
		System.out.println();
		new Practice_C_MethodReference().useMethodReference();
	}
	
	void useMethodReference() {
		FunctionalOne one = FunctionalReference :: useStatic;
		one.withoutReturn("one ref");

		FunctionalTwo two = new FunctionalReference("20") :: useInstance;
		System.out.println(two.withReturn("two ref"));
		
		FunctionalThree three = FunctionalReference :: new;
		three.withoutReturn("30");
		
//		sayHello instance method is in current class.
		FunctionalFour four = this :: sayHello;
		four.withoutReturn();
	}
	
	static void useLambda() {
		FunctionalOne one = m -> System.out.println(m);
		one.withoutReturn("Functional One");
		
		FunctionalTwo two = m -> m + "Two ";
		two.withReturn("Functional");
		
		FunctionalThree three = m -> System.out.println("Functional Three" + m);
		three.withoutReturn(" test");
	}
}

	interface FunctionalOne {
		void withoutReturn(String message);
	}
	
	@FunctionalInterface
	interface FunctionalTwo {
		String withReturn(String message);
	}
	
	@FunctionalInterface
	interface FunctionalThree {
		void withoutReturn(String a);
	}
	
	@FunctionalInterface
	interface FunctionalFour {
		void withoutReturn();
	}
	
	class FunctionalReference {
		public FunctionalReference(String a) {
			System.out.println("Using Constructor");
		}
		
		static void useStatic(String mess) {
			System.out.println("Using static method reference with ::: " + mess);
		}
		
		String useInstance(String mess) {
			return "Using instance method with :: " + mess;
		}
	}

