package concilio;

import java.io.File;
import java.io.FilenameFilter;

public class OnlyControlFileFilter implements FilenameFilter {

	public boolean accept(File dir, String s) {
		if(s.endsWith(".control"))
			return true;
		
		return false;
	}
	

}
