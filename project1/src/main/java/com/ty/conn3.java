package com.ty;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import org.postgresql.Driver;
import java.util.Properties;

public class conn3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileInputStream f=new FileInputStream("cap_db_properties");
			Properties p=new Properties();
			p.load(f);
			
			Class.forName("org.postgresql.Driver");
			
			String recieve_url=p.getProperty("url");
			Connection con=DriverManager.getConnection(recieve_url,p);
			System.out.println(con);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
