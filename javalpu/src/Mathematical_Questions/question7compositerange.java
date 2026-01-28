package Mathematical_Questions;
import java.util.Scanner;
public class question7compositerange {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int starting=s.nextInt();//2
	int ending=s.nextInt();//50
	
	for(int i=starting;i<=ending;i++) {
		boolean isprime=true;
		for(int j=2;j*j<=i;j++) {
			if(i%j==0) {
				isprime=false;
				break;
			}
		}
		if(!isprime) {
			System.out.println(i);
		}
	}
}
}

