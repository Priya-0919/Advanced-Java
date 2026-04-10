package company;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FetchRecords {
	static String url="jdbc:postgresql://localhost:5432/ty?user=postgres&password=root";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("org.postgresql.Driver");
			Connection con=DriverManager.getConnection(url);
			String sql="select * from employee";
			PreparedStatement ps= con.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				int id=rs.getInt(1);
				String name=rs.getString(2);
				int age=rs.getInt(3);
				System.out.println(id+","+name+","+age);
			}
			con.close();
			
		} catch (Exception                           e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
