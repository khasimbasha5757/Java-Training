package ArrayList;
import java.util.*;
public class All {
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			ArrayList <Student> a=new ArrayList<>();
			a.add(new Student(101,"Prabhas"));
			a.add(new Student(102,"SRK"));
			a.add(new Student(103,"Lion"));
			a.add(new Student(104,"Tiger"));
			Iterator<Student> it=a.iterator();
			int num=sc.nextInt();
			Student found=null;
			while(it.hasNext()) {
				Student s=it.next();
				if(s.sid==num) {
					found=s;
					break;
				}
			}
			if(found!=null) {
				System.out.println(found.sname);}
			else {
				System.out.println("No name");
			}
		}
}
