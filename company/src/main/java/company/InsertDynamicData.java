package company;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertDynamicData {

	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/ty?user=postgres&password=root";;
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection=DriverManager.getConnection(url);
			String sql="INSERT INTO employee VALUES (?,?,?)";
			PreparedStatement preparedStatement=connection.prepareStatement(sql);
			preparedStatement.setInt(1, 103);
			preparedStatement.setString(2,"sam");
			preparedStatement.setInt(3,20);
			preparedStatement.execute();
			connection.close();
			System.out.println("data inserted");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
