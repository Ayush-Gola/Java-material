package First;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FifthClassResultSet {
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
			
			String q="select * from table1";
			Statement stmt=conn.createStatement();
			
			ResultSet s=stmt.executeQuery(q);
			
			while(s.next()) {
				int id=s.getInt("tId");
				String name=s.getString("tName");
				String city=s.getString("tCity");
				System.out.println("Id: "+id+" "+"Name: "+name+" "+"City: "+city);
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
