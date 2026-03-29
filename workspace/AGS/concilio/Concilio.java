package concilio;

import java.sql.*;

public class Concilio {

	public static void main(String[] args)
	throws ClassNotFoundException, SQLException {
		
		Class.forName("org.postgresql.Driver");  // load the driver
		
		Shelter sh = new Shelter(1);
		System.out.println(sh.getShelterID() + "\t" + sh.getName());

		Evacuee_AGS ea = new Evacuee_AGS(1,2);
		System.out.println(ea.getShelterID() + "\t" + ea.getEvacID() + "\t" + ea.getLastName() + "\t" + ea.getTimeEntered().toString());
		
		Evacuee_DGS ed = new Evacuee_DGS(2,1);
		System.out.println(ed.getShelterID() + "\t" + ed.getEvacID() + "\t" + ed.getLastName() + "\t" + ed.getDOB().toString());
		
		Evacuee_AGS ea2 = new Evacuee_AGS(4,2);
		System.out.println(ea2.getShelterID() + "\t" + ea2.getEvacID() + "\t" + ea2.getLastName() + "\t" + ea2.getTimeEntered().toString());

		double ms = ea.calcMatchScore(ea2);
		System.out.println("ms = " + ms);
		
		Evacuee_DGS ed2 = new Evacuee_DGS();
		ed2.setShelterID(1);
		ed2.setFirstName("Sam");
		ed2.setLastName("Spade");
		ed2.setStreet("123 Simple Street");
		ed2.setCity("Lombard");
		ed2.setState("IL");
		ed2.setZip("60482");
		ed2.setHomePhone("6305559284");
		ed2.setSought(true);
		ed2.setEnteredByShelterID(1);
		ed2.setEnteredByEvacID(2);
		int red2 = ed2.add();
		System.out.println(red2 + " records added to DGS.");
		
		Evacuee_AGS ea3 = new Evacuee_AGS(15,1);
		ea3.setFirstName("Tom");
		ea3.setNickName("Jerry");
		int rea3 = ea3.commit();
		System.out.println(rea3 + " records changed in AGS.");
		
		
	}
	
}
