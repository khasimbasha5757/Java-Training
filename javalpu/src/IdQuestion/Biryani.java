package IdQuestion;

public class Biryani implements Comparable<Biryani>{
		int id;
		String name;
		Biryani(int id,String name){
			this.id=id;
			this.name=name;
		}
		public String toString() {
			return id+" "+name;
		}
		public int compareTo(Biryani b) {
				return this.id-b.id;
		}
}