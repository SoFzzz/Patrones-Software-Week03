package pharmacy.products.medicine;

public class PhysicalMedicine implements Medicine {
    private String name = "Ibuprofeno 400mg";
    private double price = 12500.0;
    private boolean available = true; // available on shelf

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }
    
    @Override
    public String toString() {
        return name + " - $" + price + (available ? " (On Shelf)" : " (Out of Stock)");
    }
}
