package org.library.repository;

import org.library.model.BookModel;

public class BookRepositoryImpl implements BookRepository{

	private BookModel model[]; // array of reference
	int index;
	private static int bookSize = 5;
	public BookRepositoryImpl() {
		index=0;
		model=new BookModel[bookSize]; // array of reference 5 reference - null
		bookSize = model.length;
		System.out.println("Library Capacity "+bookSize);
	}
	
	// add new book
	@Override
	public boolean isaddNewBook(BookModel model) {
		// TODO Auto-generated method stub
		if(index<5){
			model.setId(index+1);			
			this.model[index]=model;
			index++;
			return true;
		}
		else {
			return false;
		}
	}

	// view book
	@Override
	public BookModel[] getAllBooks() {
		return model;
	}

	//update book
	@Override
	public boolean updateBook(BookModel book) {
		for(int i = 0; i < model.length; i++){
			if(model[i]!=null && model[i].getId()==book.getId()) 
			{
				model[i].setName(book.getName());
				model[i].setAuthor(book.getAuthor());
				model[i].setPrice(book.getPrice());
				return true;
			}
		}
		return false;
	}

	//delete book
	@Override
	public boolean deleteBook(int id) {
		for(int i = 0; i < model.length; i++) {
			if(model[i] != null && model[i].getId()==id) {
				model[i] = null;     // delete book
				return true;
			}
		}
		return false;
	}

	// search book
	@Override
	public BookModel searchBook(int id) {
		for(int i = 0; i < model.length; i++){
			if(model[i]!=null && model[i].getId()==id) {
				return model[i];
			}
		}
		return null;
	}

	
	public static int getTotalBookCount() {
		return bookSize;
	}
	
	
}
