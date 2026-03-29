package concilio;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Shelter {
	
	public Shelter() 
	throws ClassNotFoundException, SQLException {
		db = new DB();
		sql = db.handle().createStatement(); 
	}
	
	public Shelter(int id) 
	throws ClassNotFoundException, SQLException {
		db = new DB();
		sql = db.handle().createStatement(); 
		
		this.getShelter(id);
	}
	
	public boolean getShelter(int id)
	throws ClassNotFoundException, SQLException {
		Integer shID = new Integer(id);
		
		ResultSet results = sql.executeQuery("Select * from shelter where shelterID = " + shID);
		
		boolean success = results.next();
		if(success) {
			shelterID = results.getInt("shelterid");
			name = results.getString("name");
			street = results.getString("street");
			city = results.getString("city");
			state = results.getString("state");
			zip = results.getString("zip");
			phone = results.getString("phone");
		}
		
		return success;
	}
	
	public int getShelterID() { return shelterID; 	}
	public String getName() { return name; }
	public String getStreet() { return street; }
	public String getCity() { return city; }
	public String getState() { return state; }
	public String getZip() { return zip; }
	public String getPhone() { return phone; }
	
	public void displayAllShelters() 
	throws ClassNotFoundException, SQLException {
		System.out.println("Now executing the command: select * from shelter");
		
		ResultSet results = sql.executeQuery("select * from shelter;");
		if (results != null) {
			while (results.next()) {
				System.out.println(
						results.getInt("shelterid") + "\t" +
						results.getString("name") + "\t" +
						results.getString("street") + "\t" +
						results.getString("city") + "\t" +
						results.getString("state") + "\t" +
						results.getString("zip") + "\t" +
						results.getString("phone") + "\n"
				);
			}
		}
		results.close();
		
		db.handle().close();
	}
	
	private int shelterID;
	private String name;
	private String street;
	private String city;
	private String state;
	private String zip;
	private String phone;
	
	private DB db;
	private Statement sql;
}
