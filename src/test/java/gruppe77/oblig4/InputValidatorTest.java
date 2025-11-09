package gruppe77.oblig4;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import gruppe77.oblig4.util.InputValidator;

public class InputValidatorTest {

	private InputValidator valider = new InputValidator();
	@Test
	void navnErRettLengde() {
		//Tester Fornavnvalidator lengde
		assertFalse(valider.fornavnValidator("x"));
		assertFalse(valider.fornavnValidator("x     "));
		assertFalse(valider.fornavnValidator("     x"));
		assertFalse(valider.fornavnValidator("xxxxxxxxxxxxxxxxxxxxxxxxx"));
		assertTrue(valider.fornavnValidator("John"));

		//Tester Etternavnvalidator lengde
		assertFalse(valider.etternavnValidator("x"));
		assertFalse(valider.etternavnValidator("x   "));
		assertFalse(valider.etternavnValidator("   x"));
		assertFalse(valider.etternavnValidator("xxxxxxxxxxxxxxxxxxxxxxx"));
		assertTrue(valider.etternavnValidator("Springer"));
	}
	
	@Test
	void navnFolgerMonster() {
		//Tester at dobbel bindestrek gir false
		assertFalse(valider.fornavnValidator("Jonny--Roger"));
		assertTrue(valider.fornavnValidator("Jonny-Roger"));
		
		//Tester at liten bokstav i begynnelse gir false
		assertFalse(valider.fornavnValidator("kåre"));
		assertTrue(valider.fornavnValidator("Kåre"));
		assertFalse(valider.fornavnValidator("Kåre-willoch"));
		assertTrue(valider.fornavnValidator("Kåre-Willoch"));
		
		assertFalse(valider.etternavnValidator("kåre"));
	}
	
	@Test
	void navnErNull() {
		//Tester at null gir false
		assertFalse(valider.fornavnValidator(null));
		assertFalse(valider.etternavnValidator(null));
	}
	
	
	@Test
	void nummerValidering() {
		//Tester at null gir false
		assertFalse(valider.mobilValidator(null));
		
		//Tester at dersom nummer ikkje er 8 siffer gir false
		assertTrue(valider.mobilValidator("91850814"));
		assertFalse(valider.mobilValidator("3254"));
		assertFalse(valider.mobilValidator("325489327423"));

		//Tester at bokstaver gir false
		assertFalse(valider.mobilValidator("hallo ring ring"));
		assertFalse(valider.mobilValidator("copycats"));
	}
	
	@Test
	void passordValidering() {
		//Tester at like passord gir true
		assertTrue(valider.passordValidator("DaT108", "DaT108"));
		assertFalse(valider.passordValidator("DaT108", "dat108"));
		
		//Tester at for kort lengde gir false
		assertFalse(valider.passordValidator("hallo", "hallo"));
		
		//Tester at null gir false
		assertFalse(valider.passordValidator(null, null));
		assertFalse(valider.passordValidator("DaT108", null));
		assertFalse(valider.passordValidator(null, "DaT108"));
		
	}
}
