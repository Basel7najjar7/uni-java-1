//Student name: Basel Najjar, Student ID: 1220073.

package Assignment2;

/*Task2: Library class
	Create a Library class that contains an array of Books (with max 30 books).*/
public class Library {

	Book [] books = new Book[30];
	int index = 0;	

	/*The Library class has the following methods:
	newBook : which adds a new book object to the Library’s array*/
	public void newBook(Book b) {
		if (index < 30) {
			books[index] = b;
			index++; 
		} else {
			System.out.println("books array is full");
		}

	}

	/*	borrowBook : search for a book in the Library’s array using book’s title (or part of the title) and if it’s
		found and not borrowed mark it as borrowed else show a meaningful error message. 
	Considering the following:
		o You can’t borrow a book twice unless it has been returned.
		o If the book is not in the Library’s array, it should indicate that the book is not available*/
	public void borrowBook(String b) {
		boolean bookFound = false;
		for(int i =0;i<index;i++) {
			if(b==books[i].getTitle()|| books[i].getTitle().contains(b)) {
				bookFound = true;
				if(books[i].getBookBorrow() == false) {
					books[i].setBookBorrow(true);
					System.out.println("Book is borrowed successfully.");
					break;
				}else {
					System.out.println("Unfortunately, this book is borrowed You can’t borrow a book twice unless it has been returned.");
				}
			}
		}
		if (bookFound==false) {
			System.out.println("Unfortunately, this book is not available in our library.");
		}
	}

	//	returnBook : if a book was borrowed mark it to indicates that it has been returned.
	public void returnBook(String b) {
		boolean bookFound = false;
		for (int i = 0; i <index; i++) {
			if(b==books[i].getTitle()||books[i].getTitle().contains(b)) {
				bookFound=true;
				if(books[i].getBookBorrow()==true) {
					books[i].setBookBorrow(false);
					System.out.println("You've returned the book successfuly.");
					break;
				}else {
					System.out.println("This book is not borrowed.");
				}
			}
		}
		if (bookFound==false) {
			System.out.println("Unfortunately, this book is not available in our library.");
		}
	}

	//	printAvailableBooks : should print all the available(Not borrowed) books in the library.
	public void printAvailableBooks() {
		for (int i = 0; i < index; i++) {

			if(books[i].getBookBorrow()==false) {
				System.out.println(books[i].toString());
			}
		}

	}





}