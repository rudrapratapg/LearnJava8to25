package com.deepak.learn.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ImperativeVsDeclarativeExample1 {

	public static void main(String[] args) {
		List<Integer> list = List.of(1,1,1,2,2,2,2,2,3,4,4,4,4,5,5,5,5,5,5,5);
		//Remove duplicates
		/*
		Imperative - how style of programming
		*/
		List<Integer> uniqueList1 = new ArrayList<>();
		for(Integer  i : list) {
			if(!uniqueList1.contains(i)) {
				uniqueList1.add(i);
			}
		}
		System.out.println("Unique list :"+uniqueList1);

		/**
		 Declarative - what style of programming
		 */
		List<Integer> uniqueList2 = new ArrayList<>();
		uniqueList2 = list.stream().distinct().collect(Collectors.toList());
		System.out.println("Unique list :"+uniqueList2);
		
	}

}
