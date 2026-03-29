package concilio2;

import java.text.SimpleDateFormat;
import java.util.Date;

public class FmtOutVal {
	
	// ------------------- STRINGS
	public static String fmt(String a, boolean addQuote, String delim) {
		String result = new String();
		
		if(a == null) {
			result = "null";
		} else {
			result = a;
			
			if(addQuote && ! result.startsWith("'"))
				result = "'" + result + "'";
		}
		
		if(delim.length() > 0)
			result += delim;
		
		return result;
	}
	
	public static String fmt(String a, String delim) {
		return fmt(a, true, delim);
	}
	
	public static String fmt(String a) {
		return fmt(a, ",");
	}
	
	// ----------------- BOOLEANS
	public static String fmt(boolean a, String delim) {
		return fmt(String.valueOf(a), false, delim);
	}
	
	public static String fmt(boolean a) {
		return fmt(String.valueOf(a), false, ",");
	}
	
	// ----------------- INTEGERS
	public static String fmt(int a, String delim) {
		return fmt(String.valueOf(a), false, delim);
	}
	
	public static String fmt(int a) {
		return fmt(String.valueOf(a), false, ",");
	}
	
	// ----------------- DOUBLES
	public static String fmt(double a, String delim) {
		return fmt(String.valueOf(a), false, delim);
	}
	
	public static String fmt(double a) {
		return fmt(String.valueOf(a), false, ",");
	}	
	
	// ----------------- DATES
	public static String dateToString(Date a) {
		if(a != null) {
			SimpleDateFormat fmtDate = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
			return fmtDate.format(a);
		} else {
			return null;
		}
	}
	
	public static String fmt(Date a, String delim) {
		return fmt(dateToString(a), true, delim);
	}
	
	public static String fmt(Date a) {
		return fmt(dateToString(a), true, ",");
	}
	
}
