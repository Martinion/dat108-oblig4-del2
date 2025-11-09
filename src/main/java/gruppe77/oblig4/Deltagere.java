package gruppe77.oblig4;

import java.util.Arrays;
import java.util.List;

import gruppe77.oblig4.service.PassordService;
import gruppe77.oblig4.util.Password;

public class Deltagere {
	
	private static String salt = PassordService.genererTilfeldigSalt();
	
	public static List<Deltager> deltagere = Arrays.asList(
			new Deltager("Jonas", "Johnson", "90909090", new Password(PassordService.hashMedSalt("Hunter2", salt), salt), "m"),
			new Deltager("Per", "Carlsen", "90809090", new Password(PassordService.hashMedSalt("passord1", salt), salt), "m"),
			new Deltager("Fabian", "Bavian", "90909190", new Password(PassordService.hashMedSalt("ZxFvvgfd%@dXxf", salt), salt), "m"),
			new Deltager("Hans", "Jansen", "91929394", new Password(PassordService.hashMedSalt("Hans123454", salt), salt), "m"),
			new Deltager("James", "Parker", "90709091", new Password(PassordService.hashMedSalt("xXJægerenXx", salt), salt), "m"));
}
