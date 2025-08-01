package systeem;

import java.util.List;
import java.util.Scanner;

public class Menu {
    static Scanner scanner = new Scanner(System.in);
    CustomerManager customerManager = new CustomerManager();
    Bestellingen bestellingen =new Bestellingen();
    static List<Producten> producten = ProductImporter.importeerVanCSV("src/resources/productlist.csv");
    
    public static void start() {
        int keuze;
        CustomerManager.importeerKlantenVanCSV("src/resources/CustomerLijst.csv");
        System.out.println("Producten geladen: " + producten.size()); 
        do {
            System.out.println("\n=== Klantbeheer Systeem ===");
            System.out.println("1. Een nieuwe klant toevoegen");
            System.out.println("2. Klant gegevens weergeven");
            System.out.println("3. Een bestelling aanmaken");
            System.out.println("4. Bestellingen weergeven");
            System.out.println("5. Een klant verwijderen/bijwerken");
            System.out.println("6. De applicatie afsluiten");
            System.out.print("Maak een keuze: ");

            keuze = scanner.nextInt();
            scanner.nextLine(); // buffer clean

            switch (keuze) {
                case 1 -> CustomerManager.AddCustomer();
                case 2 -> CustomerManager.findCustomerByNumber();
                case 3 -> Bestellingen.MaakBestelling(producten);
                case 4 -> Bestellingen.ToonBestellingen();
                case 5 -> CustomerManager.verwijderOfUpdateKlant();
                case 6 -> System.out.println("Applicatie afgesloten.");
                default -> System.out.println("Verkeerde bewerking, probeer opnieuw.");
            }

        } while (keuze != 6); // sluiten
    }
}
