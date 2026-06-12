package com.gqt.JavaCodes.FileHandling;

import java.util.ArrayList;
import java.util.Collections;

public class Example9 {

	public static void main(String[] args) {
		ArrayList<String> al= new ArrayList<String>();
		al.add("virat");
		al.add("abhishek");
		al.add("rohit");
		al.add("dhoni");
		al.add("shreyas");
		System.out.println(al);
		System.out.println("----------------------");
		Collections.sort(al);
		System.out.println(al);
	}

}
