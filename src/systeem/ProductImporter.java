package systeem;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProductImporter {
	public static List<Producten> importeerVanCSV(String bestandspad) {
        List<Producten> producten = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(bestandspad))) {
            String regel;
            reader.readLine(); // header atla
            while ((regel = reader.readLine()) != null) {
                String[] delen = regel.split(",");
                int id = Integer.parseInt(delen[0]);
                String naam = delen[1];
                double prijs = Double.parseDouble(delen[2]);
                int voorraad = Integer.parseInt(delen[3]);
                producten.add(new Producten(id, naam, prijs, voorraad));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return producten;
    }
	 }
