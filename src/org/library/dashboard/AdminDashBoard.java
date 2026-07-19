package org.library.dashboard;
import java.util.*;

import org.library.model.*;
import org.library.service.*;

public class AdminDashBoard {
	int choice;
	public AdminDashBoard(){
	  Scanner sc = new Scanner(System.in);
	  BookService bookService = new BookServiceImpl();
	  MemberService memService = new MemberServiceImpl();
	  
	  do {
		  System.out.println("\n===========ADMIN DASHBOARD============\n");
		  System.out.println("1: ADD NEW BOOK");
		  System.out.println("2: VIEW BOOK");
		  System.out.println("3: UPDATE BOOK");
		  System.out.println("4: DELETE BOOK");
		  System.out.println("5: SEARCH BOOK");
		  System.out.println("6: ADD NEW MEMBER");
		  System.out.println("7: VIEW ALL MEMBER");
		  System.out.println("8: ISSUE BOOK TO MEMBER");
		  System.out.println("9: COLLECT BOOK FROM MEMBER");
		  System.out.println("10: EXIT");
		  System.out.println("Enter Your Choice :");
		  choice = sc.nextInt();
		  
		  switch(choice){
		  case 1: 
			  sc.nextLine();
			  System.out.println("Enter Book Name Author and Price Of Book");
			  String name = sc.nextLine();
			  String author = sc.nextLine();
			  int price = sc.nextInt();
			  
			  BookModel model = new BookModel(name,author,price);
			  boolean result = bookService.isaddNewBook(model);
			  if(result){
				  System.out.println("New Book Is Added....");
			  }
			  else{
				  System.out.println("Book Cannot Added Because Unsufficient Space....");
			  }
			  break;
		  case 2:
			  bookService.showBook();
			  break;
		  case 3: 
			 System.out.println("Enter Book Id, New Book Name, New Author, and New Book Price");
			 int id = sc.nextInt();
			 sc.nextLine();
			 String name1 = sc.nextLine();
			 String author1 = sc.nextLine();
			 int price1 = sc.nextInt();
			 
			 BookModel updateBook = new BookModel();
			 updateBook.setId(id);
			 updateBook.setName(name1);
			 updateBook.setAuthor(author1);
			 updateBook.setPrice(price1);
			 
			 if(bookService.updateBook(updateBook)){
				 System.out.println("Book Update Successfully....");
			 }else {
				 System.out.println("Book Id is Not Found!!");
			 }
			  break;
		  case 4:
			  System.out.println("Enter Book Id");
			  id = sc.nextInt();
			  
			  boolean res = bookService.deleteBook(id);
			  if(res){
				  System.out.println("Book Delete Successfully.....");
			  }else {
				  System.out.println("Book Id Not Found!!");
			  }
			  break;
		  case 5:
			  System.out.println("Enter Book Id");
			  id = sc.nextInt();
			  
			  BookModel book = bookService.searchBook(id);
			  if(book != null) {
				  System.out.println("Book Found...");
				  System.out.println(book.getId()+"\t"+book.getName()+"\t"+book.getAuthor()+"\t"+book.getPrice());
			  }else {
				  System.out.println("Book Not Found....");
			  }
			  break;
		  case 6:
			  sc.nextLine();
			  System.out.println("Enter Member Name, Email, Contact and Deposit Amount");
			  name = sc.nextLine();
			  String email = sc.nextLine();
			  String contact = sc.nextLine();
			  int amount = sc.nextInt();
			  
			  MemberModel memmodel = new MemberModel();
			  memmodel.setName(name);
			  memmodel.setEmail(email);
			  memmodel.setContact(contact);
			  memmodel.setDeposit(amount);
			  result = memService.isAddNewMember(memmodel);
			  if(result){
				  System.out.println("Member Added Successfully...");
			  }
			  else {
				  System.out.println("Member is Not Added...");
			  }
			  break;
		  case 7:
			  memService.showMembers();
			  break;
		  default:
				 System.out.println("Invalid Choice!!"); 
		  }
	  }while(choice!=10);
		
		
	}
}
