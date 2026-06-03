package com.jdc.amo.optional;

import java.util.Optional;

public class A_OptionalDemo {

	

	public static void main(String[] args) {

		Data d = getData(null)
				
		var value = d.getValue();
		System.out.println(value);
	}
	
	static Optional<Data> getData(int value) {
		if(value < 0) {
			return Optional.of(null);
		}
		return Optional
	}

	static String getData(String name) {
		if( name.isEmpty()) {
			return new Data(10);
		}
		return null;
	}
}

class Data{

	private int value;
	
	public Data(int value) {
		this.value = value;
	}
	
	public int getValue() {
		return value;
	}
}

