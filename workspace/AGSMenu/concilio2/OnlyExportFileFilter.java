package concilio2;

import java.io.File;
import java.io.FilenameFilter;

public class OnlyExportFileFilter implements FilenameFilter {

	public boolean accept(File dir, String s) {
		if(s.endsWith(".export"))
			return true;
		
		return false;
	}
	

}
