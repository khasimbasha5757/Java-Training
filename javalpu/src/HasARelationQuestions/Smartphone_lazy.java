package HasARelationQuestions;
//8.	8.A Smartphone has  Sims. 
//The Sim object should be created only when when you require it.
//classes used are = smartphone_lazy,sims_lazy,SmartMain
public class Smartphone_lazy {
	private String smartname;
	
	public String getSmartname() {
		return smartname;
	}
	public void setSmartname(String smartname) {
		this.smartname = smartname;
	}
	private sims_lazy sim;
	sims_lazy getSim() {
		if(sim==null) {
			sim=new sims_lazy();
		}
		return sim;
	}
}
