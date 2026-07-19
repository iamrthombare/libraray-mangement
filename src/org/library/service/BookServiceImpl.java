package org.library.service;

import org.library.model.BookModel;
import org.library.repository.BookRepository;
import org.library.repository.BookRepositoryImpl;

public class BookServiceImpl implements BookService{

	BookRepository bookRepo = new BookRepositoryImpl();
	
	// add new book
	@Override
	public boolean isaddNewBook(BookModel model) {
		
		if(model.getName().length() == 0 && model.getAuthor().length()==0) {
			return false;    // avoid calling database API
		}
		else {
			return bookRepo.isaddNewBook(model);
		}
	}
	
	// view book
	@Override
	public void showBook() {
		BookModel arr[] = bookRepo.getAllBooks();
		System.out.println("BOOK ID\tNAME\tAUTHOR\tPRICE");
		System.out.println("------------------------------------------");
		int count = 0;
		for(int i=0; i < arr.length; i++){
			BookModel model = arr[i];
			if(model!=null){
				System.out.println(model.getId()+"\t"+model.getName()+"\t"+model.getAuthor()+"\t"+model.getPrice());
				++count;
			}
		}
		System.out.println("\nSpace for adding new book "+(arr.length-count));
	}
	
	//update book
	@Override
	public boolean updateBook(BookModel model) {
		
		return bookRepo.updateBook(model);
	}

	// delete book
	@Override
	public boolean deleteBook(int id) {
		BookModel arr[] = bookRepo.getAllBooks();
		for(int i=0; i<arr.length; i++) {
			if(arr[i]!=null && arr[i].getId()==id) {
				return bookRepo.deleteBook(id);
			}
		}
		return false;
	}

	//search book
	@Override
	public BookModel searchBook(int id) {
		BookModel arr[] = bookRepo.getAllBooks();
		for(int i=0; i<arr.length; i++){
			if(arr[i]!=null && arr[i].getId()==id) {
				return bookRepo.searchBook(id);
			}
		}
		return null;
	}
	
	

}
