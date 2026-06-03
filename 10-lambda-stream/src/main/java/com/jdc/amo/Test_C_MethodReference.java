package com.jdc.amo;

public class Test_C_MethodReference {

	public void sayHello() {
		System.out.println("Using this constructor");
	}
	public static void main(String[] args) {
		useLambda();
		System.out.println();
		
	}
	
	 void useMethodReference() {
		FunctionalOne one = FunctionalReference :: useStatic;
		one.withoutReturn("One ref");
		
		FunctionalTwo two = new FunctionalReference("20") :: useInstance;
		System.out.println(two.withReturn("two ref"));
		
		FunctionalThree three = FunctionalReference :: new;
		three.withoutReturn("30");
		
		FunctionalFour four = this :: sayHello;
		four.withoutReturn();
	}
	
	static void useLambda() {
		FunctionalOne one = s -> System.out.println(s);
		one.withoutReturn("Functonal One");
		
		FunctionalTwo two = s -> s + "two";
		two.withReturn("Functional");
		
		FunctionalThree three = s -> System.out.println(s);
		three.withoutReturn("Functional Three");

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
		System.out.println("Using Constructor !");
	}
	
	static void useStatic(String mess) {
		System.out.println("Using static method reference with ::" + mess);
		
	}
	
	String useInstance(String mess) {
		return "Using instance method with :: " + mess;
	}
}
