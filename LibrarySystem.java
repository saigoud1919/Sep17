package com.codegnan.OOP;

public class LibrarySystem {

	public static void main(String[] args) {
		Book book1=new Book("Java Programming ","James Gosling");
		Book book2=new Book("Wings of Fire","APJ Abdul Kalam");
		System.out.println("Initial Book Info");
		book1.bookDetails();
		
		System.out.println("Borrowing Operations:");
		book1.borrowBook();
		book1.borrowBook();
		
		System.out.println("Return Operations");
		book1.returnbook();
		book1.returnbook();
		
		System.out.println("Updated Info of the book");
		book1.bookDetails();

	}

}
