package com.gqt.JavaCodes.FileHandling;

import java.util.ArrayList;

public class Example10 {

	public static void main(String[] args) {
		ArrayList<String> al= new ArrayList<String>();
		al.add("virat");
		al.add("abhishek");
		al.add("rohit");
		al.add("dhoni");
		al.add("shreyas");
		System.out.println(al);
		System.out.println("----------------------");
		String min=al.stream().min((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("The min valued string is = " +min);
		System.out.println("-------------------------------");
		String max=al.stream().max((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("The max valued string is = " +max);
	}

}
