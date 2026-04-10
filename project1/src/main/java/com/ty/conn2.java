package com.ty;

import java.sql.Connection;
import java.sql.DriverManager;

public class conn2 {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/capgemini?user=postgres&password=root";

		try {
			
			Class.forName("org.postgresql.Driver");
		
			Connection con=DriverManager.getConnection(url);
			System.out.println(con);
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}
}
