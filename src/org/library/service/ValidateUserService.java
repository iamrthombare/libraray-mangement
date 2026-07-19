package org.library.service;

import org.library.dashboard.AdminDashBoard;
import org.library.dashboard.MemberDashBoard;
import org.library.model.UserModel;

public class ValidateUserService {
	
	UserModel user;
	
	public void ValidateUser(UserModel user)
	{
		this.user = user;
		if(user.getEmail().equals("admin@gmail.com") && user.getContact().equals("12345"))
		{
			System.out.println("Admin Login Successfully....");
			AdminDashBoard dashBoard = new AdminDashBoard();
		}
		else if(user.getEmail().equals("user@gmail.com") && user.getContact().equals("4567"))
		{
			System.out.println("User Login Successfully....");
			MemberDashBoard memberdashBoard = new MemberDashBoard();
		}
		else
		{
			System.out.println("Invalid UserName and Password!");
		}
	}
}
