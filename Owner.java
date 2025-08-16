import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Owner {
    private final String name;
    private final List<Restaurant> restaurants = new ArrayList<>();
    private double cash;

    public  Owner(String name, double initialCash) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Името е задължително.");
        }
        if (initialCash < 0) throw new IllegalArgumentException("Началният баланс не може да е отрицателен.");
        this.name = name.trim();
        this.cash = initialCash;
    }
    public String getName() {
        return name;
    }
    public double getCash() {
        return cash;
    }

    public List<Restaurant> getRestaurants() {
        return Collections.unmodifiableList(restaurants);
    }
    public void buyRestaurant(Restaurant restaurant, double purchasePrice) {
        if (restaurant == null) throw new IllegalArgumentException("Ресторантът е null.");
        if (purchasePrice < 0) throw new IllegalArgumentException("Цена на покупка не може да е отрицателна.");
        restaurants.add(restaurant);
        cash -= purchasePrice;
        System.out.printf("Купен ресторант '%s' за %.2f. Нов баланс: %.2f%n",
                restaurant.getName(), purchasePrice, cash);
    }
    public boolean sellRestaurant(String restaurantName, double salePrice) {
        if (salePrice < 0) throw new IllegalArgumentException("Цена на продажба не може да е отрицателна.");
        for (int i = 0; i < restaurants.size(); i++) {
            if (restaurants.get(i).getName().equalsIgnoreCase(restaurantName)) {
                Restaurant removed = restaurants.remove(i);
                cash += salePrice;
                System.out.printf("Продаден ресторант '%s' за %.2f. Нов баланс: %.2f%n",
                        removed.getName(), salePrice, cash);
                return true;
            }
        }
        System.out.println("Ресторант с име '" + restaurantName + "' не е намерен.");
        return false;
    }
    public double getTotalProfit() {
        double sum = 0.0;
        for (Restaurant r : restaurants) {
            sum += r.getProfit();
        }
        return sum;
    }
    public double getRestaurantProfit(String restaurantName) {
        for (Restaurant r : restaurants) {
            if (r.getName().equalsIgnoreCase(restaurantName)) {
                return r.getProfit();
            }
        }
        throw new IllegalArgumentException("Няма ресторант с име: " + restaurantName);
    }
}
