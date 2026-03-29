package concilio;

import java.sql.*;

public class DB {
	
	public DB() 
	throws ClassNotFoundException, SQLException {
		db = DriverManager.getConnection("jdbc:postgresql:" + database, 
				username, password); // connect to the database
	}
	
	public Connection handle() {
		return db;
	}
	
	private Connection db;  // the database connection
	
	// storage for the database parameters
	private String database = "concilio_v1";
	private String username = "hassem";
	private String password = "YOUR_PASSWORD_HERE";
	
}
