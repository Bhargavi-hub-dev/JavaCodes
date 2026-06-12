package com.gqt.JavaCodes.FileHandling;

import java.io.*;
public class FileProgram1 {

	public static void main(String[] args) throws IOException {
		String p1="D://IOPrgs//Input.txt";
		String p2="D://IOPrgs//Output.txt";
		FileInputStream fis=new FileInputStream(p1);
		int temp;
		FileOutputStream fos=new FileOutputStream(p2);
		while((temp=fis.read())!=-1)
		{
			fos.write(temp);
		}
		fos.close();
		fis.close();
		
		

	}

}
