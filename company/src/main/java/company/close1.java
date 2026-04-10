package company;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class close1 {

	public static void main(String[] args) {
		
		String url="jdbc:postgresql://localhost:5432/ty?user=postgres&password=root";
		Connection connection=null;
		try {
			Class.forName("org.postgresql.Driver");
			
			connection=DriverManager.getConnection(url);
			System.out.println(connection);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			
			if(connection!=null) {
				try {
					connection.close();
				} catch (SQLException e) {
				
					e.printStackTrace();
				}
			}
			
		}
	}

}
