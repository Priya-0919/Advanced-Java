package studetails;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class StudentDetails {
	static String url="jdbc:postgresql://localhost:5432/student?user=postgres&password=root";
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("org.postgresql.Driver");
			Connection con=DriverManager.getConnection(url);
			String sql="INSERT INTO studetails VALUES (?,?,?)";
			PreparedStatement pst=con.prepareStatement(sql);
			pst.setInt(1, 101);
			pst.setString(2, "Aron");
			pst.setString(3, "CSE");
			pst.addBatch();
			
			pst.setInt(1, 102);
			pst.setString(2, "Lily");
			pst.setString(3, "ECE");
			pst.addBatch();
			
			pst.setInt(1, 103);
			pst.setString(2, "Jasmine");
			pst.setString(3, "AIDS");
			pst.addBatch();
			
			pst.executeBatch();
			
			String sql1="UPDATE studetails SET dept='EEE' where regno=103";
			PreparedStatement pst1= con.prepareStatement(sql1);
			pst1.executeQuery();
			
			Statement st=con.createStatement();
					}
		catch (Exception e) {
			
			e.printStackTrace();
		}
		
		
	}

}
