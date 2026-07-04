package com.deepak.learn.java8;

import java.util.stream.IntStream;

public class ImperativeVsDeclarativeExample2 {

	public static void main(String[] args) {
		/*
		Imperative - how style of programming
		*/
		int sum=0;
		for(int i=0;i<=10;i++) { // If this code need to run in multi-threaded environment, then we will have to create thread
			sum = sum+i;
		}
		System.out.println("Sum using imperative approach :"+sum);

		/**
		 Declarative - what style of programming
		 */
		int sum2 = IntStream.rangeClosed(0, 10) // we can use .parallel() method to run the code in multi-threaded environment
//				.parallel()
				.sum();
		System.out.println("Sum using declarative approach :"+sum2);
		
	}

}
