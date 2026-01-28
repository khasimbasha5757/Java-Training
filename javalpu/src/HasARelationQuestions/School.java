package HasARelationQuestions;
//5.	A School has Principal. 
//The principal should be instantiated as soon as the school object is created.
//Classes created are=School,Principal,PrinceMain
public class School {
	private Principal p=new Principal();
	Principal getPrince() {
		return p;
	}
}
