package com.ty;

import java.sql.DriverManager;
import java.sql.SQLException;
import org.postgresql.Driver;

public class project1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Driver driver= new Driver();
		try {
			DriverManager.registerDriver(driver);
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		System.out.println("driver registered");
	}

}
