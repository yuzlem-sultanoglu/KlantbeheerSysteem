package systeem;

public class BestellingItem {
	private Producten product;
    private int aantal;

    public BestellingItem(Producten product, int aantal) {
        this.product = product;
        this.aantal = aantal;
    }

    @Override
    public String toString() {
        return product.toString() + ", Aantal: " + aantal;
    }
}
