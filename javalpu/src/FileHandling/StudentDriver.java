package FileHandling;
import java.io.*;
public class StudentDriver {
		public static void main(String[] args) throws Exception{
			Student s=new Student(101,"Khasim");
			FileOutputStream fs=new FileOutputStream("student.txt");
			ObjectOutputStream os=new ObjectOutputStream(fs);
			os.writeObject(s);
			os.close();
			fs.close();
			FileInputStream fis=new FileInputStream("student.txt");
			ObjectInputStream ois=new ObjectInputStream(fis);
			Student ss=(Student)ois.readObject();
			System.out.println(ss.sid);
			System.out.println(ss.sname);
			System.out.println(ss);
		}
}
