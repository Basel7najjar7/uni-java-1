//Student name: Basel Najjar, Student ID: 1220073.

package Assignment2;

/*Task 1 :Book class:
	Create a Book class using at least the following 5 attributes:
	o Title, Author, Edition, Publisher, and Language.*/
public class Book {
	private String Title;
	private String Author;
	private int Edition;
	private String Publisher;
	private int Date;
	private String language;
	private int pages;
	private String ISBN_10;
	//	Hint: consider a new Boolean attribute inside the book class to handle the borrow.
	boolean bookBorrow = false;

	/*	Create two constructors as follow:
	o No-argument constructor: that creates a book object using the default 
 	“Computer security” values.*/
	public Book() {
		this.Title = "Computer security";
		this.Author = "Matt Bishop";
		this.Edition = 2;
		this.Publisher = "Addison-Wesley Professional";
		this.Date = 2019;
		this.language = "English";
		this.pages = 1136;
		this.ISBN_10 = "0201440997 I";
		this.bookBorrow = false;
	}	

	//	o A constructor with arguments using the basic 5 attributes that mentioned before.
	public Book(String Title, String Author, int Edition, String Publisher, int Date, String language, int pages, String ISBN_10,boolean bookBorrow) {
		this.Title = Title;
		this.Author = Author;
		this.Edition = Edition;
		this.Publisher = Publisher;
		this.Date = Date;
		this.language = language;
		this.pages = pages;
		this.ISBN_10 = ISBN_10;
		this.bookBorrow = bookBorrow;
	}

	/*Create a public method called “toString” that returns a string contains the book object
 	information.*/
	public String toString() {
		return "Book [Title=" + Title + ", Author=" + Author + ", Edition=" + Edition + ", Publisher=" + Publisher
				+ ", Date=" + Date + ", language=" + language + ", pages=" + pages + ", ISBN_10=" + ISBN_10
				+ ", bookBorrow=" + bookBorrow + "]";
	}
	
	
// A getter for Title:
	public String getTitle() {
		return Title;
	}
// A setter for title:
	public void setTitle(String Title) {
		this.Title = Title;
	}


// A getter for Author:
	public String getAuthor() {
		return Author;
	}
// A setter for Author:
	public void setAuthor(String Author) {
		this.Author = Author;
	}


// A getter for Edition:	
	public int getEdition() {
		return Edition;
	}
// A setter for Edition:
	public void setEdition(int Edition) {
		this.Edition = Edition;
	}
	

// A getter for Publisher:
	public String getPublisher() {
		return Publisher;
	}
// A setter for Publisher:
	public void setPublisher(String Publisher) {
		this.Publisher = Publisher;
	}

	
// A getter for Date:
	public int getDate() {
		return Date;
	}
// A setter for Date:	
	public void setDate(int Date) {
		this.Date = Date;
	}
	

// A getter for Language:
	public String getLanguage() {
		return language;
	}
// A setter for Language:	
	public void setLanguage(String language) {
		this.language = language;
	}
	

// A getter for Pages:	
	public int getPages() {
		return pages;
	}
// A setter for Pages:	
	public void setPages(int pages) {
		this.pages = pages;
	}
	

// A getter for ISBN_10:		
	public String getISBN_10() {
		return ISBN_10;
	}
// A setter for ISBN_10:	
	public void setISBN_10(String ISBN_10) {
		this.ISBN_10 = ISBN_10;
	}
	

// A getter for BookBorrow:		
	public boolean getBookBorrow() {
		return bookBorrow;
	}
// A setter for bookBorrow:	
	public void setBookBorrow(boolean bookBorrow) {
		this.bookBorrow = bookBorrow;
	}


}
