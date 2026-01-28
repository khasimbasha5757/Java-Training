package String_Questions;

public class Fifth {
public static void main(String[] args) {
	String word="khasim basha";
	String res="";
	char ch;
	for(int i=0;i<word.length();i++) {
		ch=word.charAt(i);
		if(i%2!=0) {
			ch=Character.toUpperCase(word.charAt(i));
		}
		res+=ch;
	}
	System.out.println(res);
}
}
