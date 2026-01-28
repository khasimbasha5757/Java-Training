package String_Questions;
public class Forth {
public static void main(String[] args) {
	String word="   Kha   sim   ";
	int count=0;
	for(int i=0;i<word.length();i++) {
		char c=word.charAt(i);
		if(c==' ') {
			count++;
		}
	}
	System.out.println(count);
}
}
