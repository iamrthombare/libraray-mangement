package org.library.repository;

import org.library.model.BookModel;

public interface BookRepository {
	public boolean isaddNewBook(BookModel model);
	public BookModel[] getAllBooks();
	public boolean updateBook(BookModel model);
	public boolean deleteBook(int id);
	public BookModel searchBook(int id);

}
