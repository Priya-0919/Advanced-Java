package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;

public class conn1 {

	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/capgemini";
		String user="postgres";
		String password="root";
		// TODO Auto-generated method stub
		try {
			Class.forName("org.postgresql.Driver");
			Connection con= DriverManager.getConnection(url,user,password);
			System.out.println(con);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("class loaded");
	}

}
