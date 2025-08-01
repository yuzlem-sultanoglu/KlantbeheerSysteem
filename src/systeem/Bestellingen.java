package systeem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bestellingen {
	static Scanner scanner = new Scanner(System.in);
	static List<BestellingItem> bestellingLijst = new ArrayList<>();
	static List<Order> alleOrders = new ArrayList<>();

	public static void MaakBestelling(List<Producten> producten) {

		System.out.print("Voer klantnummer in voor deze bestelling: ");
		long klantNummer = scanner.nextLong();
		scanner.nextLine();
		System.out.println("=== Producten Lijst ===");
		ProductViewer.toonProducten(producten);
		List<BestellingItem> tijdelijkeLijst = new ArrayList<>();
		double totaalPrijs = 0;
		while (true) {
			System.out.print("Voer product-ID in (of 0 om te stoppen): ");
			int id = scanner.nextInt();
			if (id == 0) {
				break;
			}

			System.out.print("Aantal stuks: ");
			int aantal = scanner.nextInt();

			Producten gekozen = null;
			for (Producten p : producten) {
				if (p.getProductId() == id) {
					gekozen = p;
					break;
				}
			}

			if (gekozen != null) {
				if (gekozen.getVoorraad() >= aantal) {
					gekozen.setVoorraad(gekozen.getVoorraad() - aantal);
					bestellingLijst.add(new BestellingItem(gekozen, aantal));
					BestellingItem item = new BestellingItem(gekozen, aantal);
					bestellingLijst.add(item);
					tijdelijkeLijst.add(item);
					totaalPrijs += gekozen.getPrijs() * aantal;
					System.out.println("Toegevoegd aan bestelling!");
				} else {
					System.out.println("Niet genoeg voorraad. Beschikbaar: " + gekozen.getVoorraad());
				}
			} else {
				System.out.println("Product niet gevonden.");
			}
		}
		if (!tijdelijkeLijst.isEmpty()) {
			bestellingLijst.addAll(tijdelijkeLijst);

			// ==> ORDER AANMAKEN
			StringBuilder productBeschrijving = new StringBuilder();
			for (BestellingItem item : tijdelijkeLijst) {
				productBeschrijving.append(item.toString()).append(" | ");
			}

			int nieuweOrderId = alleOrders.size() + 1;

			Order order = new Order(nieuweOrderId, klantNummer, productBeschrijving.toString(), totaalPrijs);
			alleOrders.add(order);

			System.out.println("Order aangemaakt: \n" + order);
		} else {
			System.out.println("Geen producten besteld.");
		}
	}

	public static void ToonBestellingen() {
		System.out.println("\n=== Alle Bestellingen (Items) ===");
		for (BestellingItem item : bestellingLijst) {
			System.out.println(item);
		}

		System.out.println("\n=== Orders Overzicht ===");
		for (Order o : alleOrders) {
			System.out.println(o);
		}

	}
}
