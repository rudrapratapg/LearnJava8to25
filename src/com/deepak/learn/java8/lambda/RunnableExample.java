package com.deepak.learn.java8.lambda;

public class RunnableExample {

	public static void main(String[] args) {
		
		//Prior to Java 8
		Runnable runnable = new Runnable() {
			@Override
			public void run() {
				System.out.println("Inside runnable");
			}};
		new Thread(runnable)
			.start();
		
		//After Java 8
		Runnable runnable2 = () -> System.out.println("Inside runnable 2");
		new Thread(runnable2).start();
		
		//Compare the number of lines we needed in both examples
		
		//We can even shorten it like this
		new Thread( () -> System.out.println("Inside Runnable 3") ).start();

	}

}
