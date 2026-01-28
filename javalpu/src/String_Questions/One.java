package String_Questions;
public class One {
public static void main(String[] args) {
	String word="KHASIM";
	String res="";
	for(int i=0;i<word.length();i++) { 
		char ch=word.charAt(i);
		if(ch>='A' && ch<='Z') {
			ch=(char)(ch+32);
		}
		res+=ch;
	}
	System.out.println(res);
}
}