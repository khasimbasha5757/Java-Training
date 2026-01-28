package Mathematical_Questions;
import java.util.Scanner;
public class TechNumber {
public static void main(String[] args) {
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	int count=0;
	int temp=a;
	while(temp>0) {
		temp=temp/10;
		count++;
	}
	int mul=1;
	int sum=0;
	for(int i=0;i<count/2;i++) {
		mul*=10;
	}
	int x;
	while(a>0) {
		x=a%mul;
		sum+=x;
		a=a/mul;
	}
	int ans=sum*sum;
	System.out.println(ans);
	if((count%2==0) || (a==ans)) {
		System.out.println("Tech number");
	}
	else {
		System.out.println("Not a tech number");
	}
}
}
