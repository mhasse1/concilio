package concilio;

import static concilio.ConcilioConstants.EX_AGE_SCORE;
import static concilio.ConcilioConstants.EX_CELLPHONE_SCORE;
import static concilio.ConcilioConstants.EX_CITY_SCORE;
import static concilio.ConcilioConstants.EX_DOB_SCORE;
import static concilio.ConcilioConstants.EX_EMAIL_SCORE;
import static concilio.ConcilioConstants.EX_ETHNICITY_SCORE;
import static concilio.ConcilioConstants.EX_FIRST_SCORE;
import static concilio.ConcilioConstants.EX_HOMEPHONE_SCORE;
import static concilio.ConcilioConstants.EX_LAST_FIRST_SCORE;
import static concilio.ConcilioConstants.EX_LAST_SCORE;
import static concilio.ConcilioConstants.EX_NICK_SCORE;
import static concilio.ConcilioConstants.EX_SEX_SCORE;
import static concilio.ConcilioConstants.EX_STATE_SCORE;
import static concilio.ConcilioConstants.EX_STREET_SCORE;
import static concilio.ConcilioConstants.EX_UNIT_SCORE;
import static concilio.ConcilioConstants.EX_ZIP_SCORE;
import static concilio.ConcilioConstants.FZ_CELLPHONE_SCORE;
import static concilio.ConcilioConstants.FZ_CITY_SCORE;
import static concilio.ConcilioConstants.FZ_EMAIL_SCORE;
import static concilio.ConcilioConstants.FZ_FIRST_SCORE;
import static concilio.ConcilioConstants.FZ_HOMEPHONE_SCORE;
import static concilio.ConcilioConstants.FZ_LAST_SCORE;
import static concilio.ConcilioConstants.FZ_NICK_SCORE;
import static concilio.ConcilioConstants.FZ_STATE_SCORE;
import static concilio.ConcilioConstants.FZ_STREET_SCORE;
import static concilio.ConcilioConstants.FZ_ZIP_SCORE;

import java.io.PrintStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.Date;

public class Evacuee_DGS {
	private static final String TABLE = "Evacuee_DGS";
	
	public Evacuee_DGS() 
	throws ClassNotFoundException, SQLException {
		shelterID = 0;
		evacID = 0;
		firstName = new String();
		nickName = new String();
		lastName = new String();
		street = new String();
		unitNo = new String();
		city = new String();
		state = new String();
		zip = new String();
		homePhone = new String();
		cellPhone = new String();
		email = new String();
		sex = new String();
		ethnicity = new String();
		age = 0;
		dob = new Date();
		relocated = false;
		sought = false;
		enteredByShelterID = 0;
		enteredByEvacID = 0;
		copiedToMedia = false;
		timeEntered = new Date();
		timeTransfered = new Date();
		
		db = new DB();
		sql = db.handle().createStatement(); 
	}	
	
	public Evacuee_DGS(int eID, int sID) 
	throws ClassNotFoundException, SQLException {
		db = new DB();
		sql = db.handle().createStatement(); 
		
		getEvacuee(eID, sID);
	}
	
	public boolean getEvacuee(int eID, int sID)
	throws ClassNotFoundException, SQLException {
		Integer evID = new Integer(eID);
		Integer shID = new Integer(sID);
		String sqlCmd = new String();
		
		sqlCmd = "select * from " + TABLE + " where evacID = " + evID + " and shelterID = " + shID + ";";
		
		ResultSet results = sql.executeQuery(sqlCmd);
		boolean success = results.next();
		
		if(success) {
			loadVariables(results);
		}
		
		return success;
	}
	
	private void loadVariables(ResultSet results) throws SQLException {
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
	
	public int commit() 
	throws ClassNotFoundException, SQLException {
		String sqlCmd = new String();
		
		sqlCmd = "update " + TABLE + " set ";
		
//		sqlCmd += "shelterID=" + FmtOutVal.fmt(shelterID);
//		sqlCmd += "firstName=" + FmtOutVal.fmt(firstName);
//		sqlCmd += "nickName=" + FmtOutVal.fmt(nickName);
//		sqlCmd += "lastName=" + FmtOutVal.fmt(lastName);
//		sqlCmd += "street=" + FmtOutVal.fmt(street);
//		sqlCmd += "unitNo=" + FmtOutVal.fmt(unitNo);
//		sqlCmd += "city=" + FmtOutVal.fmt(city);
//		sqlCmd += "state=" + FmtOutVal.fmt(state);
//		sqlCmd += "zip=" + FmtOutVal.fmt(zip);
//		sqlCmd += "homePhone=" + FmtOutVal.fmt(homePhone);
//		sqlCmd += "cellPhone=" + FmtOutVal.fmt(cellPhone);
//		sqlCmd += "email=" + FmtOutVal.fmt(email);
//		sqlCmd += "sex=" + FmtOutVal.fmt(sex);
//		sqlCmd += "ethnicity=" + FmtOutVal.fmt(ethnicity);
//		sqlCmd += "age=" + FmtOutVal.fmt(age);
//		sqlCmd += "dob=" + FmtOutVal.fmt(dob);
//		sqlCmd += "relocated=" + FmtOutVal.fmt(relocated);
//		sqlCmd += "sought=" + FmtOutVal.fmt(sought);
//		sqlCmd += "enteredByShelterID=" + FmtOutVal.fmt(enteredByShelterID);
//		sqlCmd += "enteredByEvacID=" + FmtOutVal.fmt(enteredByEvacID);
//		sqlCmd += "copiedToMedia=" + FmtOutVal.fmt(copiedToMedia);
		sqlCmd += "timeTransfered=" + FmtOutVal.fmt(timeTransfered,"") + " where shelterID=" + shelterID + " and evacID = " + evacID+ ";";
		
		sqlCmd += ";";
				
		return sql.executeUpdate(sqlCmd);
	}
	
	public int add() 
	throws ClassNotFoundException, SQLException {
		String sqlCmd = new String();
		
		sqlCmd = "insert into " + TABLE + 
		"(shelterID,firstName,nickName,lastName,street,unitNo,city,state,zip,homePhone,cellPhone,email," + 
		"sex,ethnicity,age,dob,relocated,sought,enteredByShelterID,enteredByEvacID,copiedToMedia," + 
		"timeTransfered)" +
		" values (";
		
		sqlCmd += FmtOutVal.fmt(shelterID);
		sqlCmd += FmtOutVal.fmt(firstName);
		sqlCmd += FmtOutVal.fmt(nickName);
		sqlCmd += FmtOutVal.fmt(lastName);
		sqlCmd += FmtOutVal.fmt(street);
		sqlCmd += FmtOutVal.fmt(unitNo);
		sqlCmd += FmtOutVal.fmt(city);
		sqlCmd += FmtOutVal.fmt(state);
		sqlCmd += FmtOutVal.fmt(zip);
		sqlCmd += FmtOutVal.fmt(homePhone);
		sqlCmd += FmtOutVal.fmt(cellPhone);
		sqlCmd += FmtOutVal.fmt(email);
		sqlCmd += FmtOutVal.fmt(sex);
		sqlCmd += FmtOutVal.fmt(ethnicity);
		sqlCmd += FmtOutVal.fmt(age);
		sqlCmd += FmtOutVal.fmt(dob);
		sqlCmd += FmtOutVal.fmt(relocated);
		sqlCmd += FmtOutVal.fmt(sought);
		sqlCmd += FmtOutVal.fmt(enteredByShelterID);
		sqlCmd += FmtOutVal.fmt(enteredByEvacID);
		sqlCmd += FmtOutVal.fmt(copiedToMedia);
		sqlCmd += FmtOutVal.fmt(timeTransfered,"");
		
		sqlCmd += ");";
		
		return sql.executeUpdate(sqlCmd);
	}
	
	
	// SCORING
	public double calcMatchScore(Evacuee_DGS toCheck) {
		double scoreExact = 0;
		double scoreFuzzy = 0;
		double score = 0;
		
		if (this == toCheck) 
			return (double)0;
		
		// exact score
		scoreExact += (EX_FIRST_SCORE * exactStringMatch(this.firstName,toCheck.lastName));
		scoreExact += (EX_LAST_SCORE * exactStringMatch(this.lastName,toCheck.lastName));
		
		if(scoreExact == 9)  // first and last match
			scoreExact += EX_LAST_FIRST_SCORE;
		
		scoreExact += (EX_NICK_SCORE * exactStringMatch(this.nickName, toCheck.nickName));
		scoreExact += (EX_STREET_SCORE * exactStringMatch(this.street,toCheck.street));
		scoreExact += (EX_UNIT_SCORE * exactStringMatch(this.unitNo,toCheck.unitNo));
		scoreExact += (EX_CITY_SCORE * exactStringMatch(this.city,toCheck.city));
		scoreExact += (EX_STATE_SCORE * exactStringMatch(this.state,toCheck.state));
		scoreExact += (EX_ZIP_SCORE * exactStringMatch(this.zip,toCheck.zip));
		scoreExact += (EX_HOMEPHONE_SCORE * exactStringMatch(this.homePhone,toCheck.homePhone));
		scoreExact += (EX_CELLPHONE_SCORE * exactStringMatch(this.cellPhone,toCheck.cellPhone));
		scoreExact += (EX_EMAIL_SCORE * exactStringMatch(this.email,toCheck.email));
		scoreExact += (EX_SEX_SCORE * exactStringMatch(this.sex,toCheck.sex));
		scoreExact += (EX_ETHNICITY_SCORE * exactStringMatch(this.ethnicity,toCheck.ethnicity));
		
		if(this.age == toCheck.age)
			scoreExact += EX_AGE_SCORE;
		if(this.dob.equals(toCheck.dob))
			scoreExact += EX_DOB_SCORE;
		
		// fuzzy score
		scoreFuzzy += (FZ_FIRST_SCORE * fuzzyStringMatch(this.firstName,toCheck.firstName));
		scoreFuzzy += (FZ_LAST_SCORE * fuzzyStringMatch(this.lastName,toCheck.lastName));
		scoreFuzzy += (FZ_NICK_SCORE * fuzzyStringMatch(this.nickName,toCheck.nickName));
		scoreFuzzy += (FZ_STREET_SCORE * fuzzyStringMatch(this.street,toCheck.street));
		scoreFuzzy += (FZ_CITY_SCORE * fuzzyStringMatch(this.city,toCheck.city));
		scoreFuzzy += (FZ_STATE_SCORE * fuzzyStringMatch(this.state,toCheck.state));
		scoreFuzzy += (FZ_ZIP_SCORE * fuzzyStringMatch(this.zip,toCheck.zip));
		scoreFuzzy += (FZ_HOMEPHONE_SCORE * fuzzyStringMatch(this.homePhone,toCheck.homePhone));
		scoreFuzzy += (FZ_CELLPHONE_SCORE * fuzzyStringMatch(this.cellPhone,toCheck.cellPhone));
		scoreFuzzy += (FZ_EMAIL_SCORE * fuzzyStringMatch(this.email,toCheck.email));
		
		score = (scoreExact * 0.75) + (scoreFuzzy * 0.25);
		
		return score;
	}
	
	private double exactStringMatch(String a, String b) {
		if(a == null)
			a = " ";
		if(b == null)
			b = " ";
		
		if(a.equalsIgnoreCase(b))
			return 1;
		else
			return 0;
	}
	
	private double fuzzyStringMatch(String a, String b) {
		if((a == null && b == null) || (a.length() == 0 && b.length() == 0))
			return 0.5;
		if(a == null || a.length() == 0)
			return 0.0;
		if(b == null || b.length() == 0)
			return 0.0;
		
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
	// end SCORING
	
	
	// EXTRACT
	public int writeExtract(PrintStream es) throws SQLException {
		int count = 0;
//		Statement sqlU = db.handle().createStatement(); 
		
		//sql.executeQuery("begin;");
		db.handle().setAutoCommit(false);
		
		String sqlCmd = "select * from " + TABLE + " where timetransfered is NULL;";
		
		ResultSet results = sql.executeQuery(sqlCmd);
		if (results != null) { 
			while (results.next()) { 
				loadVariables(results);
//				sqlU.executeUpdate("update evacuee_dgs set timetransfered=now() where shelterid=" +
//						shelterID + " and evacid=" + evacID + ";");
				
				String lineout = new String();
				
				lineout += FmtOutVal.fmt(shelterID,"\t");
				lineout += FmtOutVal.fmt(evacID,"\t");
				lineout += FmtOutVal.fmt(firstName,"\t");
				lineout += FmtOutVal.fmt(nickName,"\t");
				lineout += FmtOutVal.fmt(lastName,"\t");
				lineout += FmtOutVal.fmt(street,"\t");
				lineout += FmtOutVal.fmt(unitNo,"\t");
				lineout += FmtOutVal.fmt(city,"\t");
				lineout += FmtOutVal.fmt(state,"\t");
				lineout += FmtOutVal.fmt(zip,"\t");
				lineout += FmtOutVal.fmt(homePhone,"\t");
				lineout += FmtOutVal.fmt(cellPhone,"\t");
				lineout += FmtOutVal.fmt(email,"\t");
				lineout += FmtOutVal.fmt(sex,"\t");
				lineout += FmtOutVal.fmt(ethnicity,"\t");
				lineout += FmtOutVal.fmt(age,"\t");
				lineout += FmtOutVal.fmt(dob,"\t");
				lineout += FmtOutVal.fmt(relocated,"\t");
				lineout += FmtOutVal.fmt(sought,"\t");
				lineout += FmtOutVal.fmt(enteredByShelterID,"\t");
				lineout += FmtOutVal.fmt(enteredByEvacID,"\t");
				lineout += FmtOutVal.fmt(copiedToMedia,"\t");
				lineout += FmtOutVal.fmt(timeTransfered,"");

				lineout += "\0" + lineout.hashCode();  // use hashCode as a checksum

				
				es.println(lineout);
				count++;
				
				if(es.checkError()) {
					db.handle().rollback();
					count = -1;
					break;
				}
			}		
		} 
		
		results.close();
		
		if (count > 0)
			db.handle().commit();

		return count;
	}
	
	public void closeDB() {
		try {
			sql.close();
			db.handle().close();
		} catch (SQLException e) {
			return;
		}
	}
	
	// GETS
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
	// end GETS
	
	// SETS
	public void setShelterID(int shelterID) { this.shelterID = shelterID; }
//	public void setEvacID(int evacID) { this.evacID = evacID; }  // ---------> Handled automatically on add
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
//	public void setTimeEntered(Date timeEntered) { this.timeEntered = timeEntered; }  // ---------> Handled automatically on add
	public void setTimeTransfered(Date timeTransfered) { this.timeTransfered = timeTransfered; }
	// end SETS
	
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
