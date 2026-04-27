package com.nit.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao
{
	public void insertUser(int uid,String uname,String uemail,int mob_num) throws ClassNotFoundException, SQLException
	{
	Connection conn=DBUtil.getConnection();
	String query="Insert into  user values(?,?,?,?)";
	PreparedStatement ps=conn.prepareStatement(query);
	ps.setInt(1,uid);
	ps.setString(2,uname);
	ps.setString(3,uemail);
	ps.setInt(4,mob_num);
	ps.addBatch();	
	int[] rows=ps.executeBatch();
	conn.close();
	System.out.println("no.of rows inserted is:"+rows.length);
	System.out.println("Data has been inserted successfully..");
  }
	public void updateUser(int uid,String uname,String uemail,int mob_num) throws ClassNotFoundException, SQLException
	{
		Connection conn=DBUtil.getConnection();
		String query="update user set uname=?,uemail=? ,mob_num=? where uid=?";
		PreparedStatement ps=conn.prepareStatement(query);
		ps.setString(1,uname);
		ps.setString(2,uemail);
		ps.setInt(3,mob_num);
		ps.setInt(4,uid);
		int rows=ps.executeUpdate();
		conn.close();
		System.out.println("no.of rows updated is:"+rows);
		System.out.println("Data has been updated successfully..");
	}
	public void DeleteUser(int uid) throws ClassNotFoundException, SQLException
	{
		Connection conn=DBUtil.getConnection();
		String query="Delete from user where uid=?";
		PreparedStatement ps=conn.prepareStatement(query);
		ps.setInt(1,uid);
		int rows=ps.executeUpdate();
		conn.close();
		System.out.println("no.of rows delete is:"+rows);
		System.out.println("Data has been deleted successfully..");
	}
	public void RetrivalUser(int uid) throws ClassNotFoundException, SQLException
	{
		Connection conn=DBUtil.getConnection();
		//String query="Select * from user where uid=?";
		String query="Select * from user where uname=?";
		PreparedStatement ps=conn.prepareStatement(query);
         ps.setInt(1, uid);
			
		ResultSet rs=ps.executeQuery();
		while(rs.next())
		{
			
			System.out.print(rs.getInt(1)+" ");
			System.out.print(rs.getString(2)+" ");
			System.out.print(rs.getString(3)+" ");
			System.out.println(rs.getInt(4)+" ");
		  }
		conn.close();
		System.out.println("no.of rows fetched successfully");
		
		}

		
	
}

	


