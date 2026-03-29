package concilio;

import java.sql.SQLException;


public class AGSGenMatchReportMain {
	
	public static void main(String[] args) throws ClassNotFoundException {
		
		Class.forName("org.postgresql.Driver");  // load the driver
		
		try {
			RunReport report = new RunReport();
			report.go();
			report.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}