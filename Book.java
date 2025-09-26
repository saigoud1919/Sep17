package com.codegnan.OOP;

public class Book {
	String title;
	String author;
	boolean isAvailable;
	public Book(String title,String author) {
		this.title=title;
		this.author=author;
		this.isAvailable=true;
	}
	public void borrowBook() {
		if(isAvailable) {
			isAvailable=false;
		System.out.println(title+"has been borrowed");
		}else {
			System.out.println(title+"is already borrowed. Not available");
		}
	}
	public void returnbook() {
		if(!isAvailable) {
			isAvailable=true;
			System.out.println(title+ "has been returned");
		}else {
			System.out.println(title+"was not borrowed. Cannot return");
		}
	}
	public void bookDetails() {
		System.out.println("Title :"+title);
		System.out.println("Author :"+author);
		System.out.println("Available :"+(isAvailable?"yes":"no"));
		System.out.println("----------");
	}

}
