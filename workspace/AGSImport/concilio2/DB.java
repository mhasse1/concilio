package concilio2;

import java.sql.*;

public class DB {
	
	public DB() 
	throws ClassNotFoundException, SQLException {
		// connect to the database
		db = DriverManager.getConnection(
				"jdbc:postgresql:" + database, 
				username, 
				password); 
	}
	
	public Connection handle() {
		return db;
	}
	
	private Connection db;  // the database connection
	
	private String database = "concilio_v1";
	private String username = "hassem";
	private String password = "YOUR_PASSWORD_HERE";

}
