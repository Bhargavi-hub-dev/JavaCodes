package com.gqt.JavaCodes.FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileProgram3{

	public static void main(String[] args) throws IOException {
		String p1="D://IOPrgs//Input2.txt";
		String p2="D://IOPrgs//Output2.txt";
		FileReader fr=new FileReader(p1);
		BufferedReader br=new BufferedReader(fr);
		int temp;
		FileWriter fw=new FileWriter(p2);
		BufferedWriter bw=new BufferedWriter(fw);
		while((temp=br.read())!=-1) {
			bw.write(temp);
		}
		bw.close();
		br.close();
		fw.close();
		fr.close();
		
	}

}
