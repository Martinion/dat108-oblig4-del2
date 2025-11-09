package gruppe77.oblig4;

import gruppe77.oblig4.util.Password;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(schema="Dat108Oblig4")
public class Deltager implements Comparable<Deltager> {
	
	@Id 
	private String mobil;
	@Embedded 
	private Password passord;
	private String fornavn;
	private String etternavn;
	private String kjonn;
	
	public Deltager() {
		
	}
	
	public Deltager(String fornavn, String etternavn, String mobil, Password passord, String kjonn) {
		this.fornavn = fornavn;
		this.etternavn = etternavn;
		this.mobil = mobil;
		this.passord = passord;
		this.kjonn = kjonn;
	}

	public String getKjonn() {
		return kjonn;
	}

	public void setKjonn(String kjonn) {
		this.kjonn = kjonn;
	}

	public String getFornavn() {
		return fornavn;
	}

	public void setFornavn(String fornavn) {
		this.fornavn = fornavn;
	}

	public String getEtternavn() {
		return etternavn;
	}

	public void setEtternavn(String etternavn) {
		this.etternavn = etternavn;
	}

	public String getMobil() {
		return mobil;
	}

	public void setMobil(String mobil) {
		this.mobil = mobil;
	}

	public Password getPassord() {
		return passord;
	}

	public void setPassord(Password passord) {
		this.passord = passord;
	}

	@Override
	public int compareTo(Deltager o) {
		int comp = this.fornavn.compareTo(o.fornavn);
		if(comp != 0)
			return comp;
		else
			return this.etternavn.compareTo(o.etternavn);
	}
	
}
