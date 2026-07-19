package org.library.model;

import org.library.repository.BookRepositoryImpl;

public class MemberModel extends UserModel{
	private BookModel book[];
	
	private int deposit; // 1000
	private int bookCount; // 2
	private int bookCharges; // 100
	
	public int getDeposit() {
		return deposit;
	}

	public void setDeposit(int deposit) {
		this.deposit = deposit;
	}

	public int getBookCount() {
		return bookCount;
	}

	public void setBookCount(int bookCount) {
		this.bookCount = bookCount;
	}

	public int getBookCharges() {
		return bookCharges;
	}

	public void setBookCharges(int bookCharges) {
		this.bookCharges = bookCharges;
	}

	public BookModel[] getBook() {
		return book;
	}

	public void setBook(BookModel[] book) {
		this.book = book;
	}

	public MemberModel(){
		
	}
	
	public MemberModel(int id, String name, String email, String contact) {
		super(id, name, email, contact);
	}

	public MemberModel(String email, String contact){
		super(email, contact);
		System.out.println("Member Model Login Constructor");
		int libSize = BookRepositoryImpl.getTotalBookCount();
		book = new BookModel[libSize];
	}
}
