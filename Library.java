package com.console_app;

import java.util.List;
import java.util.ArrayList;

public class Library {

	List<Book> books = new ArrayList<Book>();
	List<Member> members = new ArrayList<Member>();

	public void addMember(Member member) {
		members.add(member);
	}

	public void addBook(Book book) {
		books.add(book);
	}

	public List<Book> getBooks() {
		return books;
	}

	public boolean borrowBook(int borrowingMemberId, int borrowingBookId) {
		Member member = findMemberById(borrowingMemberId);
		if (member == null) {
			return false;
		}

		Book book = findBookById(borrowingBookId);
		if (book == null || !book.isAvailable()) {
			return false;
		}

		if (countBorrowedBooks(borrowingMemberId) >= 3) {
			return false;
		}

		book.setBorrowedByMemberId(borrowingMemberId);
		return true;
	}

	private int countBorrowedBooks(int borrowingMemberId) {
		int count = 0;
		for (Book book : books) {
			Integer borrowedId = book.getBorrowedByMemberId();
			if (borrowedId != null && borrowedId == borrowingMemberId) {
				count++;
			}
		}
		return count;
	}

	public boolean returnBook(int returningMemberId, int returningBookId) {
		Book book = findBookById(returningBookId);
		if (book == null) {
			System.out.println("Book Id was not found");
			return false;
		}
		Integer borrowerId = book.getBorrowedByMemberId();
		if (borrowerId == null || borrowerId != returningMemberId) {
			return false;
		}
		book.setBorrowedByMemberId(null);
		return true;
	}

	private Book findBookById(int borrowingBookId) {
		for (Book book : books) {
			if (book.getBookId() == borrowingBookId) {
				return book;
			}
		}
		return null;
	}

	private Member findMemberById(int borrowingMemberId) {
		for (Member member : members) {
			if (member.getMemberId() == borrowingMemberId) {
				return member;
			}
		}
		return null;
	}

	public List<Member> getMembers() {
		return members;
	}

}
