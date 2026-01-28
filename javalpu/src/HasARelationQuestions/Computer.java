package HasARelationQuestions;
//3.	A Computer has CPU and RAM. 
//Both components should be initialized as soon as the computer object is created.
//Classes used are=Computer,CPU,RAM,CompMain
public class Computer {
			private String name;
			void setName(String name) {
				this.name=name;
			}
			String getName() {
				return name;
			}
			CPU c=new CPU();
			CPU getCPU() {
				return c;
			}
			RAM r=new RAM();
			RAM getRAM() {
				return r;
			}
}
