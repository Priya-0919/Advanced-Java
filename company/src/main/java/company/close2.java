package company;

import java.sql.Connection;
import java.sql.DriverManager;

public class close2 {
	static String url="jdbc:postgresql://localhost:5432/ty?user=postgres&password=root";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("org.postgresql.Driver");
			try (Connection con=DriverManager.getConnection(url)){
				System.out.println(con);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
