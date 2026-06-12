package com.gqt.JavaCodes.FileHandling;

import java.io.File;
import java.io.IOException;

public class FileProgram9 {

	public static void main(String[] args) throws IOException {
		String p1="D:\\IOPrgs\\File1.txt";
		File f1=new File(p1);
		f1.createNewFile();//Create the file specified in the path
		System.out.println(f1.exists());//Checks if the file in the path is present or not
		System.out.println(f1.canExecute());//Checks if the file have execute rights
		System.out.println(f1.canWrite());//Checks if the file have Write rights
		System.out.println(f1.canRead());//Checks if the file have Read rights
		System.out.println(f1.getAbsolutePath());//displays the file path
		System.out.println(f1.getCanonicalPath());//displays the file path
		System.out.println(f1.getFreeSpace());//displays the space unallocated in bytes
		System.out.println(f1.getName());//displays the file path name
		System.out.println(f1.getParent());//displays the root path
		System.out.println(f1.getPath());//displays the file path
		System.out.println(f1.getTotalSpace());//displays the space available in bytes
		System.out.println(f1.getUsableSpace());//displays the usable space
		System.out.println(f1.hashCode());//unique value for the file object
		System.out.println(f1.isAbsolute());//checks if it is an absolute path or not
		System.out.println(f1.isDirectory());//checks if the path points to the Directory
		System.out.println(f1.isFile());//checks if the path points to the file
		System.out.println(f1.isHidden());//checks if the path points to hidden file
		System.out.println(f1.lastModified());//last modified value in terms of long
		System.out.println(f1.length());//prints the total number of characters in the file
		/*File f2=new File("D:\\IOPrgs\\Hidden.txt");
		System.out.println(f2.isHidden());
		File f3=new File("D:\\IOPrgs\\File2.txt");
		System.out.println(f1.renameTo(f3));
		System.out.println(f1.exists());*/
}
}
