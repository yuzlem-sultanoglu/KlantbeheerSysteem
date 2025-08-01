package systeem;

import java.util.List;
import java.util.Scanner;

public class ProductViewer {

	public static void toonProducten(List<Producten> producten) {
		System.out.println("=== Beschikbare Producten ===");
		for (Producten p : producten) {
			System.out.println(p);
		}
	}

	public static void findProductByNumber(List<Producten> producten) {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.print("Voer het product-ID in dat u zoekt: ");
			int bestelId = Integer.parseInt(scanner.nextLine());

			boolean gevonden = false;
			for (Producten p : producten) {
				if (p.getProductId() == bestelId) {
					System.out.println("Producy gevonden: " + p);
					gevonden = true;
					break;
				}
			}

			if (!gevonden) {
				System.out.println("Geen product gevonden met dit ID.");
			}
		} catch (NumberFormatException e) {

			e.printStackTrace();
		}
	}

}
