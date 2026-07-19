package org.library.service;

import org.library.model.*;

public interface BookService {
	public boolean isaddNewBook(BookModel model);
	public void showBook();
	public boolean updateBook(BookModel model);
	public boolean deleteBook(int id);
	public BookModel searchBook(int id);
}
