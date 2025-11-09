package gruppe77.oblig4.util;

import java.util.regex.Pattern;

public class InputValidator {

	private static final Pattern NAVN_PATTERN = Pattern.compile("^([A-ZÆØÅ][a-zæøå]*(\\s|-)?)+$");
    private static final Pattern MOBIL_PATTERN = Pattern.compile("^\\d{8}$");
	
	public static boolean fornavnValidator(String fn) {
		if(fn == null) {
			return false;
		}
		if(fn.trim().length() <2 || fn.trim().length() > 20) {
			return false;
		}
		if(NAVN_PATTERN.matcher(fn).matches()) {
			System.out.print("Fornavn passed");
			return true;
		}
		
		return false;
	}
	
	public static boolean etternavnValidator(String en) {
		
		if(en == null) {
			return false;
		}
		if(en.trim().length() <2 || en.trim().length() > 20) {
			return false;
		}
		if(NAVN_PATTERN.matcher(en).matches()) {
			return true;
		}
		
		return false;
	}
	
	public static boolean mobilValidator(String num) {
		if(num == null) {
			return false;
		}
		if(!(num.trim().length()==8)) {
			return false;
		}
		if(MOBIL_PATTERN.matcher(num).matches()) {
			return true;
		}
		return false;
	}
	
	public static boolean passordValidator(String passord, String passordGjn) {
		if((passord == null) || (passordGjn == null)) {
			return false;
		}
		if(passord.trim().length() <6) {
			return false;
		}
		
		if(passord.equals(passordGjn)) {
			return true;
		}
		
		return false;
	}
}