package First;

import java.sql.Connection;
import java.sql.DriverManager;

public class FirstClass {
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
			
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}

