package com.gqt.JavaCodes.FileHandling;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileProgram10 {

	public static void main(String[] args) {
		try {
			String p1="D:\\\\IOPrgs\\\\File1.txt";
			FileWriter fw=new FileWriter(p1);
			fw.write("Hello I'm Bhargavi");
			fw.close();
			System.out.println("Reading the data from the file  : ");
			FileReader fr=new FileReader(p1);
			Scanner sc=new Scanner(fr);
			while(sc.hasNextLine())
			{
				String temp=sc.next();
				System.out.println(temp);
			}
			sc.close();
			fr.close();			
		}
		catch(IOException e){
			e.printStackTrace();
			
		}
	}

}
