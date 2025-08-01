package systeem;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CustomerImporter {
	
	public static List<Customer> importeerVanCSV(String pad) {
	    List<Customer> klanten = new ArrayList<>();
	    try (BufferedReader reader = new BufferedReader(new FileReader(pad))) {
	        System.out.println("CSV bestand gevonden: " + pad);  // <-- DEBUG

	        String regel = reader.readLine(); // header overslaan
	        System.out.println("Header: " + regel);               // <-- DEBUG

	        while ((regel = reader.readLine()) != null) {
	            System.out.println("Ingelezen regel: " + regel);  // <-- DEBUG

	            String[] delen = regel.split(",");
	            if (delen.length >= 5) {
	                long klantNummer = Long.parseLong(delen[0].trim());
	                String naam = delen[1].trim();
	                String adres = delen[2].trim();
	                long telefoonNummer = Long.parseLong(delen[3].trim());
	                String email = delen[4].trim();

	                Customer klant = new Customer(klantNummer, naam, adres, telefoonNummer, email);
	                klanten.add(klant);
	            } else {
	                System.out.println("Ongeldige regel, wordt overgeslagen: " + regel);  // <-- DEBUG
	            }
	        }
	    } catch (IOException e) {
	        System.err.println("FOUT: Kan het CSV-bestand niet lezen!");
	        e.printStackTrace();
	    }
	    return klanten;
	}
}