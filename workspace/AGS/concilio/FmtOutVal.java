package concilio;

import java.text.SimpleDateFormat;
import java.util.Date;

public class FmtOutVal {
	
	// ------------------- STRINGS
	public static String fmt(String a, boolean addQuote, boolean addComma) {
		String result = new String();
		
		if(a == null) {
			result = "null";
		} else {
			result = a;
			
			if(addQuote)
				result = "'" + result + "'";
		}
		
		if(addComma)
			result += ",";
		
		return result;
	}
	
	public static String fmt(String a, boolean addComma) {
		return fmt(a, true, addComma);
	}
	
	public static String fmt(String a) {
		return fmt(a, true);
	}
	
	// ----------------- BOOLEANS
	public static String fmt(boolean a, boolean addComma) {
		return fmt(String.valueOf(a), false, addComma);
	}
	
	public static String fmt(boolean a) {
		return fmt(String.valueOf(a), false, true);
	}
	
	// ----------------- INTEGERS
	public static String fmt(int a, boolean addComma) {
		return fmt(String.valueOf(a), false, addComma);
	}
	
	public static String fmt(int a) {
		return fmt(String.valueOf(a), false, true);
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
	
	public static String fmt(Date a, boolean addComma) {
		return fmt(dateToString(a), true, addComma);
	}
	
	public static String fmt(Date a) {
		return fmt(dateToString(a), true, true);
	}
	
}
