import java.util.Objects;

public class Item {
    private final String name;
    private double price;
    private double cost;

    public Item(String name, double price, double cost) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Името не може да празно.");
        }
        if (price < 0 || cost < 0) {
            throw new IllegalArgumentException("Цената и себестойността не може да са отрицателни.");
        }
        this.name = name.trim();
        this.price = price;
        this.cost = cost;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }

    public double getCost() {
        return cost;
    }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Цената не може да е отрицателна.");
        this.price = price;
    }

    public void setCost(double cost) {
        if (cost < 0) throw new IllegalArgumentException("Себестойността не може да е отрицателна.");
        this.cost = cost;
    }
    public double getUnitMargin() {
        return price - cost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item)) return false;
        Item item = (Item) o;
        return name.equalsIgnoreCase(item.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
    @Override
    public String toString() {
        return String.format("%s (price: %.2f, cost: %.2f)", name, price, cost);
    }
}
