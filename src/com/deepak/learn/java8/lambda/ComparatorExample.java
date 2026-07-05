package com.deepak.learn.java8.lambda;

import java.util.Comparator;

public class ComparatorExample {

	public static void main(String[] args) {
		int a=1, b=2;
		//Prior to java8
		Comparator<Integer> intComparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer o1, Integer o2) {
				return o1.compareTo(o2);
			}
		};		
		int result = intComparator.compare(a, b);
		printComparatorResult(result, a, b);
		
		a = 5; b=2;
		
		//After Java 8
		Comparator<Integer> lambdaComparator = (Integer o1, Integer o2) -> o1.compareTo(o2);
		int result2 = lambdaComparator.compare(a, b);
		printComparatorResult(result2, a, b);
		
		a=3; b=3;
		result2 = lambdaComparator.compare(a, b);
		printComparatorResult(result2, a, b);

	}
	
	private static void printComparatorResult(int result, Integer o1, Integer o2) {
		if(result==-1) {
			System.out.println(o1+" is smaller than "+o2);
		} else if (result==0) {
			System.out.println(o1+" is equals to "+o2);
		} else {
			System.out.println(o1+" is greater than "+o2);
		}
	}

}
