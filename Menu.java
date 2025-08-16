import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Menu {
    private  final List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        if (item == null) throw new IllegalArgumentException("Артикулът е null.");
        if (getItemByName(item.getName()) != null) {
            throw new IllegalArgumentException("Вече има артикул с име: " + item.getName());
        }
        items.add(item);
    }
    public boolean removeItem(String name) {
        Item found = getItemByName(name);
        return found != null && items.remove(found);
    }

    public Item getItemByName(String name) {
        if (name == null) return null;
        for (Item i : items) {
            if (i.getName().equalsIgnoreCase(name)) return i;
        }
        return null;
    }

    public List<Item> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void printMenu() {
        System.out.println("---- MENU ----");
        for (Item i : items) {
            System.out.printf("* %s | price: %.2f | cost: %.2f | margin: %.2f%n",
                    i.getName(), i.getPrice(), i.getCost(), i.getUnitMargin());
        }
        System.out.println("--------------");
    }
}
