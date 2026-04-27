package com.nit.crud;

import java.sql.SQLException;

public class UserDriver
{
	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
      UserDao dao=new UserDao();
      try {
		//dao.insertUser(202,"chandra","chandrakesamreddy445@gmail.com",8897856);
    	     // dao.updateUser(201,"sita","sita@gmail.com",6723789);
		  //dao.DeleteUser(202);
	  dao.RetrivalUser(204);
    	 
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
   
	}

}
