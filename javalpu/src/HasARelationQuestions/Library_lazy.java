package HasARelationQuestions;
//7.	7.A Library has Books. Create books only when required
//classes used are Library_Lazy,Books_lazy,LibBooMain;
public class Library_lazy {
			private Books_lazy books;
			Books_lazy getLazyBooks() {
				if(books==null) {
					books=new Books_lazy();
				}
				return books;
			}
}
