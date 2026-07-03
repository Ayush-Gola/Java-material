package First;

import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.Statement;

public class SecondClass {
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
			
			//creating a query
			String q="create table table1(tId int(20) primary key auto_increment,tName varchar(200) not null,tCity varchar(400))";
			
			// create a statement
			
			Statement stmt= conn.createStatement();
			
			stmt.executeUpdate(q);
			
			System.out.println("table is created");
			
			conn.close();
		    
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}