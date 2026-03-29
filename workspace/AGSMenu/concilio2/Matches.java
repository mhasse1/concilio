package concilio2;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Matches {

	public Matches() 
	throws ClassNotFoundException, SQLException {
		db = new DB();
		sql = db.handle().createStatement(); 
	}	
	
	public Matches(int skShID, int skEvID, int soShID, int soEvID) 
	throws ClassNotFoundException, SQLException {
		db = new DB();
		sql = db.handle().createStatement(); 
		
		getMatch(skShID, skEvID, soShID, soEvID);
	}
	
	public boolean getMatch(int skShID, int skEvID, int soShID, int soEvID)
	throws ClassNotFoundException, SQLException {
		Integer seekerShelterID = new Integer(skShID);
		Integer seekerEvacID = new Integer(skEvID);
		Integer soughtShelterID = new Integer(soShID);
		Integer soughtEvacID = new Integer(soEvID);
		
		ResultSet results = sql.executeQuery(
				"select * from matches " + 
				"where seekerShelterID = " + seekerShelterID +
				"  and seekerEvacID = " + seekerEvacID +
				"  and soughtShelterID = " + soughtShelterID + 
				"  and soughtEvacID = " + soughtEvacID + ";");
		
		boolean success = results.next();
	
		if(success) {
			this.seekerShelterID = results.getInt("seekerShelterID");
			this.seekerEvacID = results.getInt("seekerEvacID");
			this.soughtShelterID = results.getInt("soughtShelterID");
			this.soughtEvacID = results.getInt("soughtEvacID");
			this.score = results.getDouble("score");
			this.timeReported = results.getDate("timeReported");
		}
		
		return success;
	}
	
	
	public boolean commit() 
		throws ClassNotFoundException, SQLException {
	
		return false;
	}
	
	public int add() 
		throws ClassNotFoundException, SQLException {
		String sqlCmd = new String();
		
		sqlCmd = "insert into matches " +  
			"(seekerShelterID,seekerEvacID,soughtShelterID,soughtEvacID,score,timeReported)" +
			" values (";

		sqlCmd += FmtOutVal.fmt(seekerShelterID);
		sqlCmd += FmtOutVal.fmt(seekerEvacID);
		sqlCmd += FmtOutVal.fmt(soughtShelterID);
		sqlCmd += FmtOutVal.fmt(soughtEvacID);
		sqlCmd += FmtOutVal.fmt(score);
		sqlCmd += FmtOutVal.fmt(timeReported, "");
	
		sqlCmd += ");";
		
		return sql.executeUpdate(sqlCmd);
	}
	
	public boolean prepMatchesResults(double minScore)
	throws ClassNotFoundException, SQLException {
		
		return false;
	}
	
	// get next match ???????????????

	
	public int getSeekerShelterID() { return seekerShelterID; }
	public int getSeekerEvacID() { return seekerEvacID; }
	public int getSoughtShelterID() { return soughtShelterID; }
	public int getSoughtEvacID() { return soughtEvacID; }
	public double getScore() { return score; }
	public Date getTimeReported() { return timeReported; }
	
	public void setSeekerShelterID(int seekerShelterID) {  this.seekerShelterID = seekerShelterID; }
	public void setSeekerEvacID(int seekerEvacID) {  this.seekerEvacID = seekerEvacID; }
	public void setSoughtShelterID(int soughtShelterID) {   this.soughtShelterID = soughtShelterID; }
	public void setSoughtEvacID(int soughtEvacID) {  this.soughtEvacID = soughtEvacID; }
	public void setScore(double score) {  this.score = score; }
	public void setTimeReported(Date timeReported) {  this.timeReported = timeReported; }
	
	public void closeDB() {
		try {
			sql.close();
			db.handle().close();
		} catch (SQLException e) {
			return;
		}
	}
	
	int seekerShelterID;
	int seekerEvacID;
	int soughtShelterID;
	int soughtEvacID;
	double score;
	Date timeReported;
	
	DB db;
	Statement sql;
}
