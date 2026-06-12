package com.gqt.JavaCodes.FileHandling;

import java.util.ArrayList;

public class Example6 {

	public static void main(String[] args) {
		ArrayList<String> al= new ArrayList<String>();
		al.add("virat");
		al.add("abhishek");
		al.add("rohit");
		al.add("dhoni");
		al.add("shreyas");
		System.out.println(al);
		System.out.println("----------------------");
		long count=al.stream().filter(s ->s.length()==5).count();
		System.out.println(count);
	}

}
