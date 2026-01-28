package HasARelationQuestions;

public class MainLib {
		public static void main(String args[]) {
			Library l=new Library();
			
			l.getBooks().setName("NCERT");
			l.getBooks().setPrice(1430);
			System.out.println(l.getBooks().getName());
			System.out.println(l.getBooks().getPrice());
			l.getBooks().setName("S.chand");
			l.getBooks().setPrice(786);
			System.out.println(l.getBooks().getName());
			System.out.println(l.getBooks().getPrice());
			l.getBooks().setName("Classmate");
			l.getBooks().setPrice(140);
			System.out.println(l.getBooks().getName());
			System.out.println(l.getBooks().getPrice());
		}
}
