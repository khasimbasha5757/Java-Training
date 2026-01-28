package Strings;

public class Practice {
public static void main(String[] args) {
		String str1[]= {"ae","cd","op"};
		String str2[]= {"aq","yd","lh"};
		int count=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<2;j++) {
			if(str1[i].charAt(j)==str2[i].charAt(j)) {
				count++;
			}
		}
		}
		System.out.println(count);
}
}
