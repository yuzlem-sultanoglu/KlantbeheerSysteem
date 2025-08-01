package systeem;

public class Customer {
	private long klantNummer;
	private String naam;
	private String address;
	private long telefoonNummer;
	private String e_mail;
	
	public long getKlantNummer() {
		return klantNummer;
	}
	public void setKlantNummer(long klantNummer) {
		this.klantNummer = klantNummer;
	}
	public String getNaam() {
		return naam;
	}
	public void setNaam(String naam) {
		this.naam = naam;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public long getTelefoonNummer() {
		return telefoonNummer;
	}
	public void setTelefoonNummer(long telefoonNummer) {
		this.telefoonNummer = telefoonNummer;
	}
	public String getE_mail() {
		return e_mail;
	}
	public void setE_mail(String e_mail) {
		this.e_mail = e_mail;
	}
	public Customer(long klantNummer, String naam, String address, long telefoonNummer, String e_mail) {
		super();
		this.klantNummer = klantNummer;
		this.naam = naam;
		this.address = address;
		this.telefoonNummer = telefoonNummer;
		this.e_mail = e_mail;
	}

}
