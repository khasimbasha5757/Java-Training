package isarelation;

public class Main {
public static void main(String[] args) {
	//parent-classname with static and non-static method 
	Super.stat();
//	Super.nostat();//it doesnt happen because with Parent class we cant call nonstatic
//	Super.stat1();//parent cant call child static or non static both as it doesnt have any connection it between both
//	Super.nostat1();//parent cant call child static or non static both as it doesnt have any connection it between both
	//Child classname with static and nonstatic;
	Sub.stat();
	Sub.stat1();
//	Sub.nostat();//parent is not having object creation for non static.
//	Sub.nostat1();//there is no reference 
	//parent object references;
	Super s=new Super();
	s.stat();
	s.nostat();
//	s.stat1();this doesnt come because we dint gave any connection for parent and child;
//	s.nostat1();this doesnt come because we dint gave any connection for parent and child;
	Sub s1=new Sub();
	s1.stat();
	s1.stat1();
	s1.nostat();
	s1.nostat1();
}
}
