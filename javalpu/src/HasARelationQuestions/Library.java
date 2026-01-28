package HasARelationQuestions;
//2.	A Library has Books. All books should be loaded when the library object is created. 
//Implement this in Java(atleast 23 books)
//classes used are = Library,Books,MainLib
public class Library {
		private Books b=new Books();
		Books getBooks() {
			return b;
		}
}
