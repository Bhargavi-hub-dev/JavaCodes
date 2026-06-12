package com.gqt.JavaCodes.FileHandling;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Example9A {

	public static void main(String[] args) {
		ArrayList<String> al= new ArrayList<String>();
		al.add("virat");
		al.add("abhishek");
		al.add("rohit");
		al.add("dhoni");
		al.add("shreyas");
		System.out.println(al);
		System.out.println("----------------------");
		List<String> res = al.stream().sorted((s1,s2)->s1.compareTo(s2)).collect(Collectors.toList());
		System.out.println(res);
	}

}
