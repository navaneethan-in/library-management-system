package com.console_app;

public class Book {
	private int bookId;
	private String title;
	private String author;
	private int yearOfPublication;
	private Integer borrowedByMemberId;

	public Book(int bookId, String title, String author, int yearOfPublication) {
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.yearOfPublication = yearOfPublication;
		this.borrowedByMemberId = null;
	}

	public boolean isAvailable() {
		return borrowedByMemberId == null;
	}

	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getYearOfPublication() {
		return yearOfPublication;
	}

	public void setYearOfPublication(int yearOfPublication) {
		this.yearOfPublication = yearOfPublication;
	}

	public Integer getBorrowedByMemberId() {
		return borrowedByMemberId;
	}

	public void setBorrowedByMemberId(Integer borrowedByMemberId) {
		this.borrowedByMemberId = borrowedByMemberId;
	}

}
