package org.library.dashboard;

import org.library.service.BookService;
import org.library.service.BookServiceImpl;

public class MemberDashBoard {

	BookService bookServicem= new BookServiceImpl();
	public MemberDashBoard()
	{
		System.out.println("Member Dashboard Executed!");
	}
}
