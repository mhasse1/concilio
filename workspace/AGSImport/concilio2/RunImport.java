package concilio2;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class RunImport {
	private BufferedOutputStream cf_stream;
	private File dir;
	private PrintStream cf;
	private Evacuee_AGS evac;
	
	public RunImport(File param) {
		dir = param;
	}
	
	@SuppressWarnings("unchecked")
	public void ImportFiles() throws IOException {	
		String line;
		ArrayList lines = new ArrayList();
		int count = 0;
		
		String[] files = new File(dir.getPath()).list(new OnlyExportFileFilter());
		
		if(files.length == 0) {
			JOptionPane.showMessageDialog(null, 
					"No export files found in directory.\n"
					+ "Please select a different location and try again.");
			return;
		}
		
		Arrays.sort(files);
		
		for(int i = 0; i < files.length; i++) {
			BufferedReader ef = new BufferedReader(new FileReader(dir.getPath() + "/" + files[i]));
			
			// read the file into memory
			while((line = ef.readLine()) != null) {
				lines.add(line);
				count++;
			}
			
			ef.close();  // we have it in memory -- may as well close it.
			
			// detect file level corruption
			if(lines.size() < 3) {
				JOptionPane.showMessageDialog(null, 
						"File corruption detected in\n"
						+ "     " + files[i] + "\n"
						+ "Please request that the information be resent.");
				continue;
			} else {
				ArrayList first = tokenize((String) lines.get(0));
				ArrayList last = tokenize((String) lines.get(lines.size() - 1));	
				
				if( !first.get(0).equals("BEGIN") ||
						!last.get(0).equals("END") ||
						!first.get(1).equals(last.get(1)) ||
						(lines.size() - 2) != Integer.valueOf((String) last.get(2)) ) {
					JOptionPane.showMessageDialog(null, 
							"File corruption detected in\n"
							+ "     " + files[i] + "\n"
							+ "Please request that the information be resent.");
					continue;
				}
			}
			
			// file is "clean" within our limits
			
			// create the control file in the same location as the export
			String cfName = files[i].replaceFirst("export","control");
			
			cf_stream = new BufferedOutputStream(new FileOutputStream(dir.getPath() + "/" + cfName));
			cf = new PrintStream(cf_stream);
			cf.println("BEGIN\t" + cfName);
			boolean importLineCorruption = false;
			
			for(int j = 1; j < (lines.size() - 1); j++) {  // skip first and last lines
				// check for line corruption
				ArrayList lineIn = tokenize((String) lines.get(j),"\0");
				if(Integer.valueOf((String) lineIn.get(1)) != lineIn.get(0).hashCode())
					importLineCorruption = true;
				
				// tokenize values
				ArrayList dataIn = tokenize((String) lineIn.get(0));  
				
				// get the record or create a new one
				try {
					evac = new Evacuee_AGS(Integer.valueOf((String) dataIn.get(0)),Integer.valueOf((String) dataIn.get(1)));
				} catch (ClassNotFoundException e) {
					JOptionPane.showMessageDialog(null, 
							"Unexpected error (RI03).  \n" 
							+ "Please contact Embeta for support.");
				} catch (SQLException e) {
					try {
						evac = new Evacuee_AGS();
					} catch (NumberFormatException e1) {
						JOptionPane.showMessageDialog(null, 
								"Unexpected error (RI04).  \n" 
								+ "Please contact Embeta for support.");
					} catch (ClassNotFoundException e1) {
						JOptionPane.showMessageDialog(null, 
								"Unexpected error (RI05).  \n" 
								+ "Please contact Embeta for support.");
					} catch (SQLException e1) {
						JOptionPane.showMessageDialog(null, 
								"Unexpected error (RI06).  \n" 
								+ "Please contact Embeta for support.");
					}
				}
				
				// if the record already existed, update the CF with the time it was first transfered to the AGS
				if(evac.getEvacID() > 0) {
					cf.println(evac.getShelterID() + "\t"
							+ evac.getEvacID() + "\t" 
							+ evac.getTimeTransfered());
					continue;
				}
				
				// load up the record
				int l = 0;
				evac.setShelterID(Integer.valueOf((String) dataIn.get(l++)));
				evac.setEvacID(Integer.valueOf((String) dataIn.get(l++)));
				evac.setFirstName((String) dataIn.get(l++));
				evac.setNickName((String) dataIn.get(l++));
				evac.setLastName((String) dataIn.get(l++));
				evac.setStreet((String) dataIn.get(l++));
				evac.setUnitNo((String) dataIn.get(l++));
				evac.setCity((String) dataIn.get(l++));
				evac.setState((String) dataIn.get(l++));
				evac.setZip((String) dataIn.get(l++));
				evac.setHomePhone((String) dataIn.get(l++));
				evac.setCellPhone((String) dataIn.get(l++));
				evac.setEmail((String) dataIn.get(l++));
				evac.setSex((String) dataIn.get(l++));
				evac.setEthnicity((String) dataIn.get(l++));
				evac.setAge(Integer.valueOf((String) dataIn.get(l++)));
				evac.setDOB((String) dataIn.get(l++));
				evac.setRelocated((String) dataIn.get(l++));
				evac.setSought((String) dataIn.get(l++));
	
				if(Integer.valueOf(Integer.valueOf((String) dataIn.get(19))) > 0)
					evac.setEnteredByShelterID(Integer.valueOf((String) dataIn.get(19)));
				
				if(Integer.valueOf((String) dataIn.get(20)) > 0)
					evac.setEnteredByEvacID(Integer.valueOf((String) dataIn.get(20)));
				
				evac.setCopiedToMedia(true);
				evac.setTimeTransfered(new Date());
							
				// write record
				try {
					evac.add();
				} catch (ClassNotFoundException e) {
					JOptionPane.showMessageDialog(null, 
							"Unexpected error (RI07).  \n" 
							+ "Please contact Embeta for support.");
				} catch (SQLException e) {
					continue;
//					JOptionPane.showMessageDialog(null, 
//							"Unexpected error (RI08).  \n" 
//							+ "Please contact Embeta for support.");
				}
				
				// update control file
				cf.println(evac.getShelterID() + "\t"
						+ evac.getEvacID() + "\t" 
						+ evac.getTimeTransfered());
				
				// run match test and update matches
				try {
					evac.matchToAll();
				} catch (ClassNotFoundException e) {
					JOptionPane.showMessageDialog(null, 
							"Unexpected error (RI09).  \n" 
							+ "Please contact Embeta for support.");
				} catch (SQLException e) {
					JOptionPane.showMessageDialog(null, 
							"Unexpected error (RI10).  \n" 
							+ "Please contact Embeta for support.");
				}
				
				evac.closeDB();
			}
			// clear lines ArrayList
			lines.clear();		
			
			cf.println("END\t" + cfName);
			cf.close();
			cf_stream.close();
			
			if (importLineCorruption) 
				JOptionPane.showMessageDialog(null, 
						"Some record corruption detected in\n"
						+ "     " + files[i] + "\n"
						+ "Please request that the site send a new export.");
			else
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
