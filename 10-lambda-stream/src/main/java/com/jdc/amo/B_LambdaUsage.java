package com.jdc.amo;

public class B_LambdaUsage {

	public static void main(String[] args) {
		withLambda();
	}


static void withLambda() {
	Producer producer = () -> {
		return 30;
	};
	int a = producer.Produce();
	System.out.println(a);
	
	Consumer consumer =  a -> System.out.println("Consumer :::" + a);
	consumer.set("test");
}

static void withoutLambda() {
	Producer p = new Producer() {
		
		@Override
		public int produce() {
			return 30;
		}
	};
	
}

@FunctionalInterface
interface Producer {
	int Produce();
}

interface Consumer {
	void set(String a);
}
}
