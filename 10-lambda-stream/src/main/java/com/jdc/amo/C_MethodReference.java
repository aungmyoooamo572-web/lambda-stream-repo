package com.jdc.amo;

public class C_MethodReference {
	
	public void sayHello() {
		
	}

	public static void main(String[] args) {
		withLambda();
		System.out.println();
//		useMethodReference();
	}
	
	 void useMethodReference() {
		FunctionalOne one = FunctionalReference :: useStatic;
		one.withoutReturn("one ref");
	
//	FunctionalReference ref = new FunctionalReference("20");
	FunctionalTwo two = new FunctionalReference("20") :: useInstance;
	System.out.println(two.withReturn("two ref"));
	
	FunctionalThree three = FunctionalReference :: new;
	three.withoutReturn("30");
	
	FunctionalFour four = this :: sayHello;
	four.withoutReturn();
	}	

	static void withLambda() {
		FunctionalOne f1 = s -> System.out.println(s);
		f1.withoutReturn("FunctionalOne");
		
		FunctionalTwo f2 = s -> s + " Two.";
		f2.withReturn(f2.withReturn("Functional"));
		
		FunctionalThree f3 = s -> System.out.println("Functional three");
		f3.withoutReturn("30");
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
	void withoutReturn(String mess);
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
		System.out.println("Using static method reference with :::" + mess);
	}
	
	String useInstance(String mess) {
		return "Using instance method with :: " +mess;
	}
}

