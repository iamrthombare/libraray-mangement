package org.library.client;
import java.util.*;

import org.library.model.*;
import org.library.service.ValidateUserService;
public class LibraryManagementApplication {

	public static void main(String[] args) {
		
		ValidateUserService userService = new ValidateUserService();
		UserModel user = null;
		do {
			Scanner sc = new Scanner(System.in);
			System.out.println("========LIBRARY MANAGEMENT SYSTEM========\n");			
			System.out.println("1 : Admin Login");
			System.out.println("2 : Member Login");
			System.out.println("3 : Exit");
			System.out.println("Enter Your Choice");
			int choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice){
			case 1:
				System.out.println("Enter Username and Password : ");
	            String email = sc.nextLine();
	            String contact = sc.nextLine();
				user = new AdminModel(email, contact);
				userService.ValidateUser(user);
				break;
			case 2:
				System.out.println("Enter Username and Password : ");
	            email = sc.nextLine();
	            contact = sc.nextLine();
				user = new MemberModel(email, contact);
				userService.ValidateUser(user);
				break;
			case 3:
				System.out.println("Thank You...");
				System.exit(0);
			default:
				System.out.println("Invalid Choice!!");
			}
			
		}while(true);

	}

}
