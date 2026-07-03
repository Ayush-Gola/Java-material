package First;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class FourthClassDynamicUserInput {
	public static void main(String []args) {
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
			
			BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter name:");
			String na=br.readLine();
			System.out.println("Enter city:");
			String ci=br.readLine();
			
			pstmt.setString(1,na);
			pstmt.setString(2, ci);
			
			pstmt.executeUpdate();
			
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
