package systeem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CustomerManager {
	private static List<Customer> customers = new ArrayList<>();
	private static Scanner scanner = new Scanner(System.in);
	;
	public static void AddCustomer() {

		System.out.print("KlantNummer: ");
		long nummer = Long.parseLong(scanner.nextLine());

		System.out.print("Naam: ");
		String naam = scanner.nextLine();

		System.out.print("Address: ");
		String adres = scanner.nextLine();

		System.out.print("TelefoonNummer: ");
		long tel = Long.parseLong(scanner.nextLine());

		System.out.print("E-mail: ");
		String email = scanner.nextLine();

		Customer customer = new Customer(nummer, naam, adres, tel, email);
		customers.add(customer);

		System.out.println("Nieuwe klant toegevoegd: " + customer);
	}
	public static void importeerKlantenVanCSV(String bestandspad) {
	    List<Customer> ingelezenKlanten = CustomerImporter.importeerVanCSV(bestandspad);
	    customers.addAll(ingelezenKlanten);
	    System.out.println(ingelezenKlanten.size() + " klanten succesvol geïmporteerd.");
	}
	public void listCustomers() {
		System.out.println("\n=== Klant List ===");
		for (Customer c : customers) {
			System.out.println(c);
		}
	}

	public static void findCustomerByNumber() {
		System.out.print("Voer het klantNummer in om te zoeken: ");
		long zoekNummer = Long.parseLong(scanner.nextLine());

		boolean found = false;
		for (Customer customer : customers) {
			if (customer.getKlantNummer() == zoekNummer) {
				System.out.println("Klant gevonden: " + customer);
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Er is geen klant gevonden voor dit nummer.");
		}
	}

	public static void verwijderOfUpdateKlant() {
		System.out.print("Voer het klantnummer in van de klant die u wilt bijwerken/verwijderen: ");
		long nummer = Long.parseLong(scanner.nextLine());

		Customer gevonden = null;
		for (Customer klant : customers) {
			if (klant.getKlantNummer() == nummer) {
				gevonden = klant;
				break;
			}
		}

		if (gevonden == null) {
			System.out.println("Geen klant gevonden met nummer: " + nummer);
			return;
		}

		System.out.println("Klant gevonden: " + gevonden.getNaam());
		System.out.println("Wat wilt u doen?");
		System.out.println("1. Klantgegevens bijwerken");
		System.out.println("2. Klant verwijderen");
		System.out.print("Maak een keuze: ");
		int keuze = Integer.parseInt(scanner.nextLine());

		if (keuze == 1) {
			// update
			System.out.print("Nieuwe naam (" + gevonden.getNaam() + "): ");
			String nieuweNaam = scanner.nextLine();
			if (!nieuweNaam.isBlank())
				gevonden.setNaam(nieuweNaam);

			System.out.print("Nieuw adres (" + gevonden.getAddress() + "): ");
			String nieuwAdres = scanner.nextLine();
			if (!nieuwAdres.isBlank())
				gevonden.setAddress(nieuwAdres);

			System.out.print("Nieuw telefoonnummer (" + gevonden.getTelefoonNummer() + "): ");
			String telInput = scanner.nextLine();
			if (!telInput.isBlank())
				gevonden.setTelefoonNummer(Long.parseLong(telInput));

			System.out.print("Nieuw e-mail (" + gevonden.getE_mail() + "): ");
			String nieuwEmail = scanner.nextLine();
			if (!nieuwEmail.isBlank())
				gevonden.setE_mail(nieuwEmail);

			System.out.println("Klantgegevens bijgewerkt.");

		} else if (keuze == 2) {
			// remove klant
			customers.remove(gevonden);
			System.out.println("Klant is verwijderd.");
		} else {
			System.out.println("Ongeldige keuze.");
		}
	}

}
