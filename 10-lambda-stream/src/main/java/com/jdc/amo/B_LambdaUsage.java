package com.jdc.amo;

public class B_LambdaUsage {

	public static void main(String[] args) {
		withLambda();
	}


static void withLambda() {
	Producer p = () -> 30;
	System.out.println(p.Produce());
	
	Consumer consumer =  a -> System.out.println("Consumer :::" + a);
	consumer.set("test");
}

static void withoutLambda() {
	Producer p = new Producer() {
		
		@Override
		public int Produce() {
			return 30;
		}
	};
	System.out.println(p.Produce());
}

@FunctionalInterface
interface Producer {
	int Produce();
}

interface Consumer {
	void set(String a);
}
}
