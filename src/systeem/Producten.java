package systeem;

public class Producten {
	private int productId;
	private String productNaam;
	private double prijs;
	private  int voorraad;
	public Producten(int productId, String productNaam, double prijs, int voorraad) {
		super();
		this.productId = productId;
		this.productNaam = productNaam;
		this.prijs = prijs;
		this.voorraad = voorraad;
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductNaam() {
		return productNaam;
	}
	public void setProductNaam(String productNaam) {
		this.productNaam = productNaam;
	}
	public double getPrijs() {
		return prijs;
	}
	public void setPrijs(double prijs) {
		this.prijs = prijs;
	}
	public int getVoorraad() {
		return voorraad;
	}
	public void setVoorraad(int voorraad) {
		this.voorraad = voorraad;
	}
	 public String toString() {
	
		 
	        return "Product ID: " + productId +
	               ", Naam: " + productNaam +
	               ", Prijs: €" + prijs +
	               ", Voorraad: " + voorraad;
	    }
}
