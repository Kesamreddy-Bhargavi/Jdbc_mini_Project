package com.nit.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil 
{
	private final static  String url="jdbc:mysql://localhost:3306/jdbc_mini_db";
	private final static String uname="root";
	private final static String pswd="nareshit";
	public static Connection getConnection() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection(url,uname,pswd);
		return conn;
	}

}
