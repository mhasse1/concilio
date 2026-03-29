package concilio;

import java.sql.*;
import java.util.*;
import java.util.Date;

public class Evacuee_AGS {
	Date test;
	
	public Evacuee_AGS() 
	throws ClassNotFoundException, SQLException {
		db = new DB();
		sql = db.handle().createStatement(); 
	}	
	
	public Evacuee_AGS(int eID, int sID) 
	throws ClassNotFoundException, SQLException {
		db = new DB();
		sql = db.handle().createStatement(); 
		
		getEvacuee(eID, sID);
	}
	
	public boolean getEvacuee(int eID, int sID)
	throws ClassNotFoundException, SQLException {
		Integer evID = new Integer(eID);
		Integer shID = new Integer(sID);
		
		ResultSet results = sql.executeQuery("select * from evacuee_ags where evacID = " + evID + " and shelterID = " + shID + ";");
		
		boolean success = results.next();
	
		if(success) {
			shelterID = results.getInt("shelterID");
			evacID = results.getInt("evacID");
			firstName = results.getString("firstName");
			nickName = results.getString("nickName");
			lastName = results.getString("lastName");
			street = results.getString("street");
			unitNo = results.getString("unitNo");
			city = results.getString("city");
			state = results.getString("state");
			zip = results.getString("zip");
			homePhone = results.getString("homePhone");
			cellPhone = results.getString("cellPhone");
			email = results.getString("email");
			sex = results.getString("sex");
			ethnicity = results.getString("ethnicity");
			age = results.getInt("age");
			dob = results.getDate("dob");
			relocated = results.getBoolean("relocated");
			sought = results.getBoolean("sought");
			enteredByShelterID = results.getInt("enteredByShelterID");
			enteredByEvacID = results.getInt("enteredByEvacID");
			copiedToMedia = results.getBoolean("copiedToMedia");
			timeEntered = results.getDate("timeEntered");
			timeTransfered = results.getDate("timeTransfered");
		}
		
		return success;
	}
	
	
	public boolean commit() {
		
		return false;
	}
	
	public boolean add() {
		
		return false;
	}
	
	public double calcMatchScore(Evacuee_AGS toCheck) {
		double scoreExact = 0;
		double scoreFuzzy = 0;
		double score = 0;
		
		if (this == toCheck) 
			return (double)0;
		
		// exact score
		if(this.firstName.equalsIgnoreCase(toCheck.firstName))
			scoreExact += 4;
		if(this.lastName.equalsIgnoreCase(toCheck.lastName))
			scoreExact += 5;
		if(scoreExact == 9)
			scoreExact += 7;
		if(this.nickName.equalsIgnoreCase(toCheck.nickName))
			scoreExact += 7;
		if(this.street.equalsIgnoreCase(toCheck.street))
			scoreExact += 10;
		if(this.unitNo.equalsIgnoreCase(toCheck.unitNo))
			scoreExact += 1;
		if(this.city.equalsIgnoreCase(toCheck.city))
			scoreExact += 3;
		if(this.state.equalsIgnoreCase(toCheck.state))
			scoreExact += 3;
		if(this.zip.equalsIgnoreCase(toCheck.zip))
			scoreExact += 3;
		if(this.homePhone.equalsIgnoreCase(toCheck.homePhone))
			scoreExact += 18;
		if(this.cellPhone.equalsIgnoreCase(toCheck.cellPhone))
			scoreExact += 17;
		if(this.email.equalsIgnoreCase(toCheck.email))
			scoreExact += 12;
		if(this.sex.equalsIgnoreCase(toCheck.sex))
			scoreExact += 1;
		if(this.ethnicity.equalsIgnoreCase(toCheck.ethnicity))
			scoreExact += 2;
		if(this.age == toCheck.age)
			scoreExact += 3;
		if(this.dob.equals(toCheck.dob))
			scoreExact += 4;
	
		// fuzzy score
		scoreFuzzy += (5 * fuzzyStringMatch(this.firstName,toCheck.firstName));
		scoreFuzzy += (6 * fuzzyStringMatch(this.lastName,toCheck.lastName));
		scoreFuzzy += (8 * fuzzyStringMatch(this.nickName,toCheck.nickName));
		scoreFuzzy += (15 * fuzzyStringMatch(this.street,toCheck.street));
		scoreFuzzy += (4 * fuzzyStringMatch(this.city,toCheck.city));
		scoreFuzzy += (4 * fuzzyStringMatch(this.state,toCheck.state));
		scoreFuzzy += (4 * fuzzyStringMatch(this.zip,toCheck.zip));
		scoreFuzzy += (18 * fuzzyStringMatch(this.homePhone,toCheck.homePhone));
		scoreFuzzy += (17 * fuzzyStringMatch(this.cellPhone,toCheck.cellPhone));
		scoreFuzzy += (20 * fuzzyStringMatch(this.email,toCheck.email));

		score = (scoreExact * 0.75) + (scoreFuzzy * 0.25);

		return score;
	}
	
	private double fuzzyStringMatch(String a, String b) {
		char[] aAr = a.toCharArray();
		char[] bAr = b.toCharArray();
		
		Arrays.sort(aAr);
		Arrays.sort(bAr);
		
		if(Arrays.equals(aAr, bAr))
			// exact match
			return (double) 1;
		else {
			// how close a match do we have?
			int length = 0;
			int score = 0;
			int max = 0;
			
			if(aAr.length < bAr.length) {
				length = aAr.length;
				max = bAr.length;
			} else {
				length = bAr.length;
				max = aAr.length;
			}
			
			for(int i = 0; i < length; i++) 
				if(aAr[i] == bAr[i])
					score++;
			
			return (double) score / max;
		}
	}
	
	public int getShelterID() { return shelterID; }
	public int getEvacID() { return evacID; }
	public String getFirstName() { return firstName; }
	public String getNickName() { return nickName; }
	public String getLastName() { return lastName; }
	public String getStreet() { return street; }
	public String getUnitNo() { return unitNo; }
	public String getCity() { return city; }
	public String getState() { return state; }
	public String getZip() { return zip; }
	public String getHomePhone() { return homePhone; }
	public String getCellPhone() { return cellPhone; }
	public String getEmail() { return email; }
	public String getSex() { return sex; }
	public String getEthnicity() { return ethnicity; }
	public int getAge() { return age; }
	public Date getDOB() { return dob; }
	public boolean getRelocated() { return relocated; }
	public boolean getSought() { return sought; }
	public int getEnteredByShelterID() { return enteredByShelterID; }
	public int getEnteredByEvacID() { return enteredByEvacID; }
	public boolean getCopiedToMedia() { return copiedToMedia; }
	public Date getTimeEntered() { return timeEntered; }
	public Date getTimeTransfered() { return timeTransfered; }
	
	public void setShelterID(int shelterID) { this.shelterID = shelterID; }
	public void setEvacID(int evacID) { this.evacID = evacID; }
	public void setFirstName(String firstName) { this.firstName = firstName; }
	public void setNickName(String nickName) { this.nickName = nickName; }
	public void setLastName(String lastName) { this.lastName = lastName; }
	public void setStreet(String street) { this.street = street; }
	public void setUnitNo(String unitNo) { this.unitNo = unitNo; }
	public void setCity(String city) { this.city = city; }
	public void setState(String state) { this.state = state; }
	public void setZip(String zip) { this.zip = zip; }
	public void setHomePhone(String homePhone) { this.homePhone = homePhone; }
	public void setCellPhone(String cellPhone) { this.cellPhone = cellPhone; }
	public void setEmail(String email) { this.email = email; }
	public void setSex(String sex) { this.sex = sex; }
	public void setEthnicity(String ethnicity) { this.ethnicity = ethnicity; }
	public void setAge(int age) { this.age = age; }
	public void setDOB(Date dob) { this.dob = dob; }
	public void setRelocated(boolean relocated) { this.relocated = relocated; }
	public void setSought(boolean sought) { this.sought = sought; }
	public void setEnteredByShelterID(int enteredByShelterID) { this.enteredByShelterID = enteredByShelterID; }
	public void setEnteredByEvacID(int enteredByEvacID) { this.enteredByEvacID = enteredByEvacID; }
	public void setCopiedToMedia(boolean copiedToMedia) { this.copiedToMedia = copiedToMedia; }
	public void setTimeEntered(Date timeEntered) { this.timeEntered = timeEntered; }
	public void setTimeTransfered(Date timeTransfered) { this.timeTransfered = timeTransfered; }
	
	private int shelterID;
	private int evacID;
	private String firstName;
	private String nickName;
	private String lastName;
	private String street;
	private String unitNo;
	private String city;
	private String state;
	private String zip;
	private String homePhone;
	private String cellPhone;
	private String email;
	private String sex;
	private String ethnicity;
	private int age;
	private Date dob;
	private boolean relocated;
	private boolean sought;
	private int enteredByShelterID;
	private int enteredByEvacID;
	private boolean copiedToMedia;
	private Date timeEntered;
	private Date timeTransfered;

	private DB db;
	private Statement sql;

}
