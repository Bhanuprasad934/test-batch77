package javademo;

public class Librarybook {

	    int bookId;
	    String bookTitle;
	    String authorName;
	    int availableCopies;
	    static String libraryName;
	    static String librarianName;

	    void displayBookDetails() {
	        System.out.println("Book ID: " + bookId);
	        System.out.println("Book Title: " + bookTitle);
	        System.out.println("Author Name: " + authorName);
	        System.out.println("Available Copies: " + availableCopies);
	    }


	    void issueBook() {
	        availableCopies = availableCopies - 1;
	    }


	    void displayLibraryDetails() {
	        System.out.println("Library Name: " + libraryName);
	        System.out.println("Librarian Name: " + librarianName);
	    }

	    
	    void changeLibrarian(String newName) {
	        librarianName = newName;
	    }
	


	    public static void main(String[] args) {


	        Librarybook book1 = new Librarybook();
	        Librarybook book2 = new Librarybook();

	        
	        book1.bookId = 101;
	        book1.bookTitle = "Java Programming";
	        book1.authorName = "James Gosling";
	        book1.availableCopies = 5;

	        book2.bookId = 102;
	        book2.bookTitle = "Python Programming";
	        book2.authorName = "Guido van Rossum";
	        book2.availableCopies = 3;

	        
	        Librarybook.libraryName = "Central Library";
	        Librarybook.librarianName = "Ravi";

	        
	        book1.displayBookDetails();
	        book2.displayBookDetails();

	        book1.displayLibraryDetails();

	        book1.issueBook();
	        book2.issueBook();

	        System.out.println("\nAfter issuing one copy:");

	        book1.displayBookDetails();
	        book2.displayBookDetails();

	        
	        book1.changeLibrarian("Suresh");

	        System.out.println("\nAfter changing librarian:");
	        book1.displayLibraryDetails();
	    }
	    
	    
	    }
		

	


