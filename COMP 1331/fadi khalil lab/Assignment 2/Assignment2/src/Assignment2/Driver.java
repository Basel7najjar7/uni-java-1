//Student name: Basel Najjar, Student ID: 1220073.

package Assignment2;

/*Task 3: Driver class
	Create a Driver class to test the Library and Book classes as follow:*/
public class Driver {

	public static void main(String[] args) {

//	Add 10 different Book objects to the library.
		Library library = new Library();
//Book 1:
		Book b1 = new Book("Computer Science","Basel",1,"Basel-Wesley Professional",2023,"English",100,"0201440991 I",false);
		library.newBook(b1);
//Book 2:
		Book b2 = new Book("Math problems","Ali",2,"Ali-Wesley Professional",2022,"English",200,"0201440992 I",false);
		library.newBook(b2);
//Book 3:
		Book b3 = new Book("Arabic","Ahmad",3,"Ahmad-Wesley Professional",2021,"English",300,"0201440993 I",false);
		library.newBook(b3);
//Book 4:
		Book b4 = new Book("English vocabulary","Abdullah",4,"Abdullah-Wesley Professional",2020,"English",400,"0201440994 I",false);
		library.newBook(b4);
//Book 5:
		Book b5 = new Book("Java Programming","Mohammad",5,"Mohammad-Wesley Professional",2019,"English",500,"0201440995 I",false);
		library.newBook(b5);
//Book 6:
		Book b6 = new Book("C Programming","Fadi",6,"Fadi-Wesley Professional",2018,"English",600,"0201440996 I",false);
		library.newBook(b6);
//Book 7:
		Book b7 = new Book("C++ Programming","Sara",7,"Sara-Wesley Professional",2017,"English",700,"0201440997 I",false);
		library.newBook(b7);
//Book 8:
		Book b8 = new Book("Python Programming","Ruba",8,"Ruba-Wesley Professional",2016,"English",800,"0201440998 I",false);
		library.newBook(b8);
//Book 9 :
		Book b9 = new Book("Java Script Programming","Aseel",9,"Aseel-Wesley Professional",2015,"English",900,"0201440999 I",false);
		library.newBook(b9);
//Book 10:
		Book b10 = new Book("HTML Programming","Lamar",10,"Lamar-Wesley Professional",2014,"English",1000,"02014409910 I",false);
		library.newBook(b10);

//Borrow the 5th and 6th book from the library.	
		library.borrowBook("Java Programming");
		library.borrowBook("C Programming");

// Try to borrow the 5th book again.		
		library.borrowBook("Java Programming");

// Return the 6th book to the library.
		library.returnBook("C Programming");
		
//Print the available (Not borrowed)books in the library
		library.printAvailableBooks();
	}

}
