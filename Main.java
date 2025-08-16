//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Each restaurant have a menu and customers can order.
        // many restaurants
        // restaurant management
        // Profit analyse

        Menu menu1 = new Menu();
        menu1.addItem(new Item("Burger", 9.90, 4.10));
        menu1.addItem(new Item("Pizza", 12.50, 5.20));
        menu1.addItem(new Item("Fries", 4.20, 1.10));

        Menu menu2 = new Menu();
        menu2.addItem(new Item("Salad", 7.80, 2.40));
        menu2.addItem(new Item("Soup", 6.50, 2.00));
        menu2.addItem(new Item("Pasta", 11.90, 4.80));

        Restaurant r1 = new Restaurant("Downtown", menu1);
        Restaurant r2 = new Restaurant("Uptown", menu2);

        r1.recordSale("Burger", 120);
        r1.recordSale("Pizza", 80);
        r1.recordSale("Fries", 150);

        r2.recordSale("Salad", 150);
        r2.recordSale("Soup", 110);
        r2.recordSale("Pasta", 95);

        Owner owner = new Owner("Diana", 100_000.00);
        owner.buyRestaurant(r1, 30_000.00);
        owner.buyRestaurant(r2, 25_000.00);

        owner.sellRestaurant("Uptown", 27_000.00);

        Menu menu3 = new Menu();
        menu3.addItem(new Item("Coffee", 3.50, 0.60));
        menu3.addItem(new Item("Croissant", 2.90, 0.70));
        Restaurant r3 = new Restaurant("Central Cafe", menu3);
        r3.recordSale("Coffee", 300);
        r3.recordSale("Croissant", 180);

        owner.buyRestaurant(r3, 20_000.00);

        
    }
}