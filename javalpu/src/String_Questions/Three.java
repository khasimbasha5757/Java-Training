package String_Questions;
public class Three {
public static void main(String[] args) {
			String word="Khasim123@basha!";
			int vowelCount=0;
			int ConsonentCount=0;
			int NumberCount=0;
			int SpecialCount=0;
			for(int i=0;i<word.length();i++) {
				char ch=Character.toLowerCase(word.charAt(i));
				if(ch=='a'||ch=='e'||ch=='i'|| ch=='o'|| ch=='u') {
					vowelCount++;
				}
				else if(ch>='a' && ch<='z') {
					ConsonentCount++;
				}
				else if(ch>='0' && ch<='9') {
					NumberCount++;
				}
				else {
					SpecialCount++;
				}
			}
			System.out.println("Vowel Count :"+ vowelCount);
			System.out.println("Consonent Count : "+ConsonentCount);
			System.out.println("Number Count : "+NumberCount);
			System.out.println("SpecialCount : "+ SpecialCount);
}
}
