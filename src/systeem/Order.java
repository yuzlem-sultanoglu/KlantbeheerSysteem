package systeem;

import java.time.LocalDateTime;

public class Order {
	private int orderId;
	private long klantNummer;
	private final  LocalDateTime datum ; //Setters are not written for fields that must remain constant, such as dates.
	private String product;
	private double totaalPrijs;

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public long getKlantNummer() {
		return klantNummer;
	}

	public void setKlantNummer(long klantNummer) {
		this.klantNummer = klantNummer;
	}



	public LocalDateTime getDatum() {
		return datum;
	}

	
	

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public double getTotaalPrijs() {
		return totaalPrijs;
	}

	public void setTotaalPrijs(double totaalPrijs) {
		this.totaalPrijs = totaalPrijs;
	}

	public Order(int orderId, long klantNummer, String product, double totaalPrijs) {
		this.orderId = orderId;
		this.klantNummer = klantNummer;
		this.datum = LocalDateTime.now();
		this.product = product;
		this.totaalPrijs = totaalPrijs;
	}

	 @Override
	    public String toString() {
	        return "Order{" +
	                "orderId=" + orderId +
	                ", klantNummer=" + klantNummer +
	                ", datum=" + datum +
	                ", product='" + product + '\'' +
	                ", totaalPrijs=" + totaalPrijs +
	                '}';
	    }

}
