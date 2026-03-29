package concilio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class RunImport {
	private File dir;
	private Evacuee_DGS dgs;
	
	public RunImport(File param) {
		dir = param;
	}
	
	@SuppressWarnings("unchecked")
	public void ImportFiles() throws IOException {	
		String line;
		ArrayList lines = new ArrayList();
		int count = 0;
		
		String[] files = new File(dir.getPath()).list(new OnlyControlFileFilter());
		
		if(files.length == 0) {
			JOptionPane.showMessageDialog(null, 
					"No control files found in directory.\n"
					+ "Please select a different location and try again.");
			return;
		}
		
		Arrays.sort(files);
		
		for(int i = 0; i < files.length; i++) {
			BufferedReader ctrlf = new BufferedReader(new FileReader(dir.getPath() + "/" + files[i]));
			
			// read the file into memory
			while((line = ctrlf.readLine()) != null) {
				lines.add(line);
				count++;
			}
			
			ctrlf.close();  // we have it in memory -- may as well close it.
			
			// detect file level corruption
			if(lines.size() < 3) {
				JOptionPane.showMessageDialog(null, 
						"File corruption detected in\n"
						+ "     " + files[i] + "\n"
						+ "These records will be resent during the next export.");
				continue;
			} else {
				ArrayList first = tokenize((String) lines.get(0));
				ArrayList last = tokenize((String) lines.get(lines.size() - 1));	
				
				if( !first.get(0).equals("BEGIN") ||
						!last.get(0).equals("END") ||
						!first.get(1).equals(last.get(1)) ) {
					JOptionPane.showMessageDialog(null, 
							"File corruption detected in\n"
							+ "     " + files[i] + "\n"
							+ "These records will be resent during the next export.");
					continue;
				}
			}
			
			// file is "clean" within our limits.  Continue processing control file
			
			for(int j = 1; j < (lines.size() - 1); j++) {  // skip first and last lines
				// tokenize values
				ArrayList dataIn = tokenize((String) lines.get(j)); 
				
				// get the record or create a new one
				try {
					dgs = new Evacuee_DGS(
							Integer.valueOf((String) dataIn.get(1)),
							Integer.valueOf((String) dataIn.get(0))
							);
				} catch (ClassNotFoundException e) {
					JOptionPane.showMessageDialog(null, 
							"Unexpected error (RI03).  \n" 
							+ "Please contact Embeta for support.");
				} catch (SQLException e) {
					continue;
				}
				
				// parse the date
				SimpleDateFormat formatter = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy");
				Date t;
				
				try {
					t = formatter.parse((String) dataIn.get(2));
				} catch (ParseException e) {
					continue;
				}
				
				dgs.setTimeTransfered(t);
				
				// write the changes
				try {
					dgs.commit();
				} catch (ClassNotFoundException e) {
					JOptionPane.showMessageDialog(null, 
							"Unexpected error (RI04).  \n" 
							+ "Please contact Embeta for support.");
				} catch (SQLException e) {
					JOptionPane.showMessageDialog(null, 
							"Unexpected error (RI05).  \n" 
							+ "Please contact Embeta for support.");
				}
				
				dgs.closeDB();
			}
			// clear lines ArrayList
			lines.clear();		
			JOptionPane.showMessageDialog(null, 
					"Import of \n"
					+ "     " + files[i] + "\n" 
					+ "completed successfully.");
		}
		
		JOptionPane.showMessageDialog(null,"Import complete.");
	}
	
	
	@SuppressWarnings("unchecked")
	private ArrayList tokenize(String toTok, String delim) {
		ArrayList results = new ArrayList();
		
		StringTokenizer st = new StringTokenizer(toTok, delim, false); 
		
		while(st.hasMoreTokens()) 
			results.add(st.nextToken());
		
		return results;
	}
	
	private ArrayList tokenize(String toTok) {
		return tokenize(toTok,"\t");
	}
	
}
