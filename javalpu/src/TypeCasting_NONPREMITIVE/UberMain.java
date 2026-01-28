package TypeCasting_NONPREMITIVE;

import java.util.Scanner;

public class UberMain {
public static void main(String[] args) {
	Uber u=new Uber();
	u.show();
	Scanner s=new Scanner(System.in);
	int a=s.nextInt();
	switch(a) {
	case 1:
		Uber u1=new Mini();
		Mini m1=(Mini)u1;
		System.out.println(m1.price);
		break;
	case 2:
		Uber u2=new Sedan();
		Sedan s1=(Sedan)u2;
		System.out.println(s1.price);
		break;
	case 3:
		Uber u3=new Luxury();
		Luxury l=(Luxury)u3;
		System.out.println(l.price);
		break;
	}
	
}
}
