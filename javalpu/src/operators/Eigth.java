package operators;

public class Eigth {
		public static void main(String args[]) {
			String username="Khasim";
			String password="basha";
			String account="locked";
			int attempts=0;
			int limit=1;
			System.out.println((username=="Khasim" && password=="basha" && account!="locked")?("Allowed login"):("Login Failed ") + (++attempts)+(" attempt so it is ")+(((++attempts)==limit)?(account="locked"):(account="unlocked")));
		}
}
