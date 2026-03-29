package concilio;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

public class RunReport {
	private DB db;
	private Statement sql_ev1;
	private Statement sql_ev2;
	private Statement sql_ma1;
	private Statement sql_ma2;
	
	public RunReport() throws ClassNotFoundException, SQLException {
		db = new DB();
		sql_ev1 = db.handle().createStatement();
		sql_ev2 = db.handle().createStatement();
		sql_ma1 = db.handle().createStatement();
		sql_ma2 = db.handle().createStatement();
	}
	
	public void go() throws SQLException, ClassNotFoundException {
		int reported = 0;
		
		// get the records
		String sqlCmd = "select * from matches where score >= 50 and timereported is null order by score desc;);";
		
		System.out.printf("\t%10s\t%10s\t%-25s\t%6s\n", "Shelter ID", "Evacuee ID", "Last, First Name", "Score");
		System.out.printf("\t%10s\t%10s\t%-25s\t%6s\n", "----------", "----------", "----------------", "-----");
				
		ResultSet matches = sql_ma1.executeQuery(sqlCmd);
		if (matches != null) { 
			while (matches.next()) { 
				Evacuee_AGS e1 = new Evacuee_AGS(matches.getInt("seekerEvacID"), matches.getInt("seekerShelterID"));
				Evacuee_AGS e2 = new Evacuee_AGS(matches.getInt("soughtEvacID"), matches.getInt("soughtShelterID"));
				Evacuee_AGS seeker = null;
				Evacuee_AGS sought = null;

				if((e1.getSought() && e2.getSought())  ||
						(e1.getEvacID() == e2.getEvacID() && 
								e1.getShelterID() == e2.getShelterID())) {
					String updt = "update matches set timeReported=\'" + new Date() + "\' where" 
					+ " seekerEvacID=" + matches.getInt("seekerEvacID") + " and"
					+ " seekerShelterID=" + matches.getInt("seekerShelterID") + " and"
					+ " soughtEvacID=" + matches.getInt("soughtEvacID") + " and"
					+ " soughtShelterID=" + matches.getInt("soughtShelterID") + ";";
					
					sql_ma2.executeUpdate(updt);
					continue;
				}
				
				if( !e1.getSought() && !e2.getSought() ) {
					seeker = e1;
					sought = e2;
				}
				
				if(e1.getSought()) {
					seeker = new Evacuee_AGS(e1.getEnteredByEvacID(), e1.getEnteredByShelterID());
					sought = e2;
				}
				
				if(e2.getSought()) {
					seeker = new Evacuee_AGS(e2.getEnteredByEvacID(), e2.getEnteredByShelterID());
					sought = e1;
				}

				if((seeker.getSought() && sought.getSought())  ||
						(seeker.getEvacID() == sought.getEvacID() && 
								seeker.getShelterID() == sought.getShelterID())) {
					continue;
				}			
				if(seeker != null) {
					System.out.printf("%6s:\t%10d\t%10d\t%-25s\t %3.2f\n",  
							"Seeker",
							seeker.getShelterID(), 
							seeker.getEvacID(), 
							seeker.getLastName() + ", " + seeker.getFirstName(), 
							matches.getDouble("score"));
					System.out.printf("%6s:\t%10d\t%10d\t%-25s\n\n",
							"Sought", 
							sought.getShelterID(), 
							sought.getEvacID(), 
							sought.getLastName() + ", " + sought.getFirstName());
					
					reported++;
				}
				
				String updt = "update matches set timeReported=\'" + new Date() + "\' where" 
					+ " seekerEvacID=" + matches.getInt("seekerEvacID") + " and"
					+ " seekerShelterID=" + matches.getInt("seekerShelterID") + " and"
					+ " soughtEvacID=" + matches.getInt("soughtEvacID") + " and"
					+ " soughtShelterID=" + matches.getInt("soughtShelterID") + ";";
				
				sql_ma2.executeUpdate(updt);
			}
			matches.close();
		}	
		
		if(reported == 0)
			System.out.println("\nNo new matches to report.");
	}

	public void close() throws SQLException {
		sql_ev1.close();
		sql_ev2.close();
		sql_ma1.close();
		db.handle().close();
	}
	
}
