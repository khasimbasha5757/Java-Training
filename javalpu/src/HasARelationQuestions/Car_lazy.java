package HasARelationQuestions;

//6.	6.A Car has an Engine. 
//Create the engine with the 
//help of helper method when required
//classes used are= Car_lazy,Engine_lazy,ObjectCarMainLazy

public class Car_lazy {
		private Engine_lazy eng;
		Engine_lazy getEngine() {
			if(eng==null) {
				eng=new Engine_lazy();
			}
			return eng;
		}
	
}
