package company;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertData {

	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/ty?user=postgres&password=root";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection=DriverManager.getConnection(url);
			//System.out.println(connection);
			
			//String sql="INSERT INTO employee VALUES(101,'Priya',21)"; //static query
			String sql="INSERT INTO employee VALUES(102,'Tom',10)";
			Statement statement=connection.createStatement();
			statement.execute(sql);
			connection.close();
			System.out.println("Data inserted");
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
