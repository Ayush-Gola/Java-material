package First;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class ThirdClassPreparedStatement {
	public static void main(String[]args) {
		try {
			//loading the driver
			Class.forName("com.mysql.jdbc.Driver");
			//creating the connection object
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb",
					"root","12345");
			//checking whether connection is made or not
			if(conn.isClosed()) {
				System.out.println("Connection is not created");
			}
			else {
				System.out.println("Connection is created");
			}
			
			String q="insert into table1(tName,tCity) values(?,?)";
			
			PreparedStatement pstmt=conn.prepareStatement(q);
			
			pstmt.setString(1,"Ayush Gola");
			pstmt.setString(2,"Lucknow");

			pstmt.executeUpdate();
			
			System.out.println("inserted...");
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
