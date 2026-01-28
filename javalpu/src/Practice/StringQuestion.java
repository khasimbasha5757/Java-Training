package Practice;
import java.util.*;
public class StringQuestion {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	String str=s.nextLine();
	for(int i=0;i<str.length();i++) {
		if(!((str.charAt(i)>='a' && str.charAt(i)<='z') || (str.charAt(i)>='A' && str.charAt(i)<='Z'))){
			System.out.println("It is an invalid");
			return;
	}
	}
	str=str.toUpperCase();
	System.out.println(str);
	int count=0;
	for(int i=0;i<str.length();i++) {
		for(int j=1;j<str.length();j++) {
			if(str.charAt(i)==str.charAt(j)) {
				count++;
			}
		}
	}
	System.out.println(count);
}
}
