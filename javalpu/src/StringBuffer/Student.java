package StringBuffer;

public class Student {
	public static void main(String[] args) {
//	StringBuffer sb=new StringBuffer();
//		System.out.println(sb.capacity());
//		StringBuffer sb=new StringBuffer("Hello");
//		System.out.println(sb.capacity());
//		sb.append(" Hai");
//		System.out.println(sb);
//		sb.append("WREVTRGBVFEDFEVGRBHTNBGRVFECDSFVGBH");
//		System.out.println(sb.capacity());
		StringBuffer sb=new StringBuffer("Hello");
//		sb.append("xascdvfbfgfdsasxdcvbfbcdevfgbhntrgefdwecefvgbrgvfecdwxswdcefvrbg");
		System.out.println(sb.capacity());
		sb.replace(0, 4,"Khasim");
		System.out.println(sb);
		System.out.println(sb.indexOf("o"));
		System.out.println(sb.charAt(2));
		System.out.println(sb.delete(0, 3));
//		functions in string buffer;0
//		capacity,aooend,length,insert,reverse,charAt,indexOf,lastIndexOf,delete,deleteCharAt,replace,setCharAt;
	}
}