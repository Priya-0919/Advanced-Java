package company;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertUsingBatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:postgresql://localhost:5432/ty?user=postgres&password=root";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection=DriverManager.getConnection(url);
			String sql="INSERT INTO department VALUES (?,?,?)";
			PreparedStatement preparedStatement= connection.prepareStatement(sql);
			
			preparedStatement.setInt(1, 1001);
			preparedStatement.setString(2,"sd");
			preparedStatement.setInt(3,50);
			preparedStatement.addBatch();
			
			preparedStatement.setInt(1, 1002);
			preparedStatement.setString(2,"hr");
			preparedStatement.setInt(3,20);
			preparedStatement.addBatch();
			
			preparedStatement.setInt(1, 1003);
			preparedStatement.setString(2,"st");
			preparedStatement.setInt(3,70);
			preparedStatement.addBatch();
			
			preparedStatement.executeBatch();
			connection.close();
			System.out.println("records inserted");
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
