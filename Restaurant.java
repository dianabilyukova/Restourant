import java.util.*;

public class Restaurant {
    private final String name;
    private final Menu menu;
    private final Map<Item, Integer> sales = new HashMap<>();

    public Restaurant(String name, Menu menu) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Името на ресторанта е задължително.");
        }
        if (menu == null) throw new IllegalArgumentException("Менюто е задължително.");
        this.name = name.trim();
        this.menu = menu;
    }

    public String getName() {
        return name;
    }

    public Menu getMenu() {
        return menu;
    }
    public  void recordSale(String itemName, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Количество трябва да е > 0.");
        Item item = menu.getItemByName(itemName);
        if (item == null) {
            throw new IllegalArgumentException("Няма такъв артикул в менюто: " + itemName);
        }
        sales.merge(item, quantity, Integer::sum);
    }
    public void recordSale(Item item, int quantity) {
        if (item == null) throw new IllegalArgumentException("Артикулът е null.");
        if (quantity <= 0) throw new IllegalArgumentException("Количество трябва да е > 0.");
        if (menu.getItemByName(item.getName()) == null) {
            throw new IllegalArgumentException("Артикулът не е част от менюто на този ресторант.");
        }
        sales.merge(item, quantity, Integer::sum);
    }

    public double getRevenue() {
        double sum = 0.0;
        for (Map.Entry<Item, Integer> e : sales.entrySet()) {
            sum += e.getKey().getPrice() * e.getValue();
        }
        return sum;
    }
    public double getCostOfGoods() {
        double sum = 0.0;
        for (Map.Entry<Item, Integer> e : sales.entrySet()) {
            sum += e.getKey().getCost() * e.getValue();
        }
        return sum;
    }

    public double getProfit() {
        return getRevenue() - getCostOfGoods();
    }
    public void resetSales() {
        sales.clear();
    }
}
