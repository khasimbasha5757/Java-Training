package Strings;

public class All_methods {
		void Concat() {
			String a="Khasim";
			String b=" Basha";
			System.out.println(a.concat(b));
		}
		void length() {
			String a="Khasim basha";
			System.out.println(a.length());
		}
		void charAt() {
			String a="Apple";
			System.out.println(a.charAt(1));
		}
		void compareTo() {
			String a="Prabhas";
			String b="Dinosaur";
			System.out.println(a.compareTo(b));
		}
		void equals() {
			String a="Khasim";
			String b="Basha";
		System.out.println(a.equals(b));
		}
		void StartsWith() {
		String a="Khasim";
		System.out.println(a.startsWith("B"));
		}
		void endsWith() {
		String a="Basha";
		System.out.println(a.endsWith("a"));
		}
		void toUpperCase() {
		String a="khasim";
		System.out.println(a.toUpperCase());
		}
		void toLowerCase() {
		String a="BASHA";
		System.out.println(a.toLowerCase());
		}
		void trim() {
		String a="   Khasim basha   ";
		System.out.println(a.trim());
		}
		void split(){
		String a="Prabhas Dinosaur";
		String arr[]=a.split(" ");
		for(String s:arr) {
				System.out.println(s);
			}
		}		
}