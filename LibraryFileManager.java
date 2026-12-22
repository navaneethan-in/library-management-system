package com.console_app;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LibraryFileManager {
	public void saveFile(Library library, String fileName) throws IOException {
		/*
		 * File file = new File("E:\\XploreIT_Projects\\library_data.txt");
		 * if(file.createNewFile()) { System.out.println("File Created."); }else {
		 * System.out.println("Not Created."); } FileWriter fileWriter= new
		 * FileWriter("E:\\XploreIT_Projects\\library_data.txt"); fileWriter.write();
		 */
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
			for (Member member : library.getMembers()) {
				writer.write("MEMBER|" + member.getMemberId() + "|" + member.getName());
				writer.newLine();
			}
			for (Book book : library.getBooks()) {
				Integer borrowerMemberId = book.getBorrowedByMemberId();
				String borrowerId = borrowerMemberId == null ? "" : borrowerMemberId.toString();
				writer.write("BOOK|" + book.getBookId() + "|" + book.getTitle() + "|" + book.getAuthor() + "|"
						+ book.getYearOfPublication() + "|" + borrowerId);
				writer.newLine();
			}
		}

	}

	public void loadFile(Library library, String fileName) throws IOException {
		try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] parts = line.split("\\|", -1);
				if (parts.length == 3 && parts[0].equals("MEMBER")) {
					int memberId = Integer.parseInt(parts[1]);
					String memberName = parts[2];
					library.addMember(new Member(memberId, memberName));
				} else if (parts.length == 6 && parts[0].equals("BOOK")) {
					int bookId = Integer.parseInt(parts[1]);
					String title = parts[2];
					String author = parts[3];
					int year = Integer.parseInt(parts[4]);
					Book book = new Book(bookId, title, author, year);
					if (!parts[5].isEmpty()) {
						int borrowerId = Integer.parseInt(parts[5]);
						book.setBorrowedByMemberId(borrowerId);
					}
					library.addBook(book);

				}
			}
		}
	}

}
