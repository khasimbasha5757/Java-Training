package FileHandling;

import java.io.*;

public class TextCreation {
	public static void main(String[] args) throws IOException{
		File f=new File("D:Folders");
		f.mkdir();
		File f1=new File(f,"Text.text");
		f1.createNewFile();
		//to write the data we have to use object FileWriter;
//		FileWriter fw=new FileWriter(f1);
//		fw.write("Hello hai namasthey aadhaab");
//		fw.close();
		BufferedWriter bw=new BufferedWriter(new FileWriter(f1));
		bw.write("class Main{\n" + "psvm(s[]a)\n{"+ "String s='Jhasu'");
		bw.close();
//		FileReader fr=new FileReader(f1);
//		int read;
//		while((read=fr.read())!=-1) {
//			System.out.print((char)read);
//		}
//			fr.close();
//	}
		BufferedReader br=new BufferedReader(new FileReader(f1));
		String reading;
		while((reading=br.readLine())!=null) {
			System.out.println(reading);
		}
	}
}
