package com.gqt.JavaCodes.FileHandling;

import java.util.ArrayList;

public class Example3 {

	public static void main(String[] args) {
		ArrayList<String> al= new ArrayList<String>();
		al.add("virat");
		al.add("abhishek");
		al.add("rohit");
		al.add("dhoni");
		al.add("shreyas");
		System.out.println(al);
		System.out.println("----------------------");
		ArrayList<String> res=new ArrayList<String>();
		for(int i=0;i<al.size();i++)
		{
			res.add(al.get(i).toUpperCase());
		}
		System.out.println(res); 
	}

}
