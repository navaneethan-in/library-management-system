package com.console_app;

import java.util.Scanner;
import java.io.IOException;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Library library = new Library();
		LibraryFileManager fileManager = new LibraryFileManager();
		String fileName = "E:\\XploreIT_Projects\\library_data.txt";
		try {
			fileManager.loadFile(library, fileName);
		} catch (IOException e) {
			System.out.println("No saved library data found.");
		} catch (Exception e) {
			System.out.println("From Exception :" + e.getMessage());
		}
		Scanner sc = new Scanner(System.in);
		boolean a = true;
		while (a) {
			System.out.println("***Welcome to Library***\nChoose the Actions to perform\n1. Add member\n2. Add book\n"
					+ "3. View all books\n4. Issue a book\n5. Return a book\n6. Exit");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.print("Member Id :");
				int memberId = sc.nextInt();
				sc.nextLine();
				System.out.print("Enter Member Name :");
				String memberName = sc.nextLine();
				library.addMember(new Member(memberId, memberName));
				System.out.println("\n******************************\n");
				System.out.println("Member Added.");
				System.out.println("\n******************************\n");
				break;
			case 2:
				System.out.print("Book ID: ");
				int bookId = sc.nextInt();
				sc.nextLine();
				System.out.print("Title: ");
				String title = sc.nextLine();
				System.out.print("Author: ");
				String author = sc.nextLine();
				System.out.print("Year Of Publication: ");
				int yearOfPublication = sc.nextInt();

				library.addBook(new Book(bookId, title, author, yearOfPublication));
				System.out.println("\n******************************\n");
				System.out.println("Book added.");
				System.out.println("\n******************************\n");
				break;
			case 3:
				for (Book book : library.getBooks()) {
					System.out.println(book.getBookId() + " | " + book.getTitle() + " | " + book.getAuthor() + " | "
							+ book.getYearOfPublication() + " | " + (book.isAvailable() ? "Available" : "Borrowed"));
				}
				break;
			case 4:
				System.out.print("Member ID: ");
				int borrowingMemberId = sc.nextInt();
				System.out.print("Book ID: ");
				int borrowingBookId = sc.nextInt();
				if (library.borrowBook(borrowingMemberId, borrowingBookId)) {
					System.out.println("Book Issued successfully.");
				} else {
					System.out.println("Issue failed.Check the member, book, and availability.");
				}
				System.out.println("\n******************************\n");
				break;
			case 5:
				System.out.print("Member ID: ");
				int returningMemberId = sc.nextInt();

				System.out.print("Book ID: ");
				int returningBookId = sc.nextInt();

				if (library.returnBook(returningMemberId, returningBookId)) {
					System.out.println("Book returned successfully.");
				} else {
					System.out.println("Return failed. Check the member and book.");
				}
				System.out.println("\n******************************\n");
				break;
			case 6:
				try {
					fileManager.saveFile(library, fileName);
					System.out.println("Library data saved.");
				} catch (IOException e) {
					System.out.println("Could not save library data: " + e.getMessage());
				}
				a = false;
				System.out.println("Goodbye.");
				System.out.println("\n******************************\n");
				break;

			default:
				System.out.println("Please choose an option from 1 to 6.");
			}
		}
		sc.close();
	}
}
//		library.addMember(new Member(101, "Gokul"));
//		library.addBook(new Book(1, "God Father", "Robber", 500));
//
//		Member member = library.findMemberById(101);
//		Book book = library.findBookById(1);
//
//		System.out.println(member.getName());
//		System.out.println(book.getTitle());
//		System.out.println(book.isAvailable());