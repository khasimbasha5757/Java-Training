package String_Questions;

public class Sixth {
	public static void main(String[] args) {
		String word="KHASIMBASHA";
		String res="";
		char ch;
		for(int i=0;i<word.length();i++) {
					ch=word.charAt(i);
					if(i%2==0) {
						ch=Character.toLowerCase(word.charAt(i));
					}
					res+=ch;
		}
		System.out.println(res);
	}
}
