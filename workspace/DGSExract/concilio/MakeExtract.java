package concilio;

import static concilio.ConcilioConstants.SHELTER_ID;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JOptionPane;

public class MakeExtract {
	private BufferedOutputStream exp;
	private File dir;
	private PrintStream exp_pr;

	
	public MakeExtract(File param) {
		dir = param;
	}
	
	public void RunExtract() throws IOException, ClassNotFoundException, SQLException {
		String filename = new String();
		String fullname = new String();
		String shelterID = new String(String.valueOf(SHELTER_ID));
		
		Date d = new Date();
		SimpleDateFormat fmtDate = new SimpleDateFormat("yyyyMMdd.HHmmss");

		filename += "0000000000".substring(0,10-shelterID.length());
		filename += shelterID + "." + fmtDate.format(d) + ".m.export";
		fullname = dir.getPath() + "/" + filename;
		
		exp = new BufferedOutputStream(new FileOutputStream(fullname));
		exp_pr = new PrintStream(exp);
		exp_pr.println("BEGIN\t" + filename);
		
		Evacuee_DGS ev = new Evacuee_DGS();
		int i = ev.writeExtract(exp_pr);
		
		exp_pr.println("END\t" + filename + "\t" + String.valueOf(i));
		
		if(i == -1)
			JOptionPane.showMessageDialog(null, 
					"Error writing export.\n" + 
					"Please select a different location and try again.");
		else if(i > 0)
			JOptionPane.showMessageDialog(null, String.valueOf(i) +
					" records exported successfully to\n" + 
					"    " + fullname);
		else 
			JOptionPane.showMessageDialog(null, 
					"No records found to export at this time.");
		
		exp_pr.close();
		exp.close();
	}
}
