package FileHandling;

import java.io.*;

public class FilesIntro{
public static void main(String[] args) throws IOException{
	File f1=new File("D:FolderJava");
	f1.mkdir();
	File f2=new File(f1,"Sample1.java");
	f2.createNewFile();
	File f3=new File(f1,"Sample2.java");
	f3.createNewFile();
	File f4=new File(f1,"Sample3.java");
	f4.createNewFile();
	System.out.println(f1.getAbsolutePath());
	File[] folder=f1.listFiles();
	if(folder!=null) {
		for(File f:folder) {
			System.out.println(f.getName());
		}
	}
}
}