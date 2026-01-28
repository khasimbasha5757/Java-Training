package HasARelationQuestions;

public class LibBooMain {
public static void main(String[] args) {
	Library_lazy lib=new Library_lazy();
	lib.getLazyBooks().setBooks(123);
	System.out.println(lib.getLazyBooks().getBooks());
}
}
