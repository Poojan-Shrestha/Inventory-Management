package inventory;

public class Main {
    public static void main(String[] args) {
        InventoryManager inventoryManager = new InventoryManager();

        // InventoryManagementSystem subscribes itself as an Observer in its constructor
        InventoryManagementSystem ims = new InventoryManagementSystem(inventoryManager);

        Sales sales = new Sales(inventoryManager);
        Damage damage = new Damage(inventoryManager, /*threshold*/ 2);

        // Create products (one brand per product, per assumption)
        Product laptop = new Product("P1", "Laptop", 55000.0, "B1");
        Product mouse = new Product("P2", "Wireless Mouse", 799.0, "B2");
        Product mouse1 = new Product("P3", "Wireless Mouse", 799.0, "B1");

        inventoryManager.createProduct(laptop, 5);
        inventoryManager.createProduct(mouse, 2);
        inventoryManager.createProduct(mouse1, 3);

        System.out.println("All products: " + inventoryManager.listProducts());

        // Sell down the laptop stock
        sales.sellProduct("P1", 4);
        System.out.println("Laptop stock left: " + inventoryManager.getQuantity("P1"));

        // Selling the last laptop triggers the out-of-stock notification
        sales.sellProduct("P1", 1);

        // Report damage on the mouse; 2 damaged units empties stock -> notification fires
        damage.reportDamage("P2", 2);

        System.out.println("Out of stock products: " + inventoryManager.checkOutOfStock());
        System.out.println("Products with damage over threshold: " + damage.check());

        // Restock the laptop
        inventoryManager.addStock("P1", 10);
        System.out.println("Laptop stock after restock: " + inventoryManager.getQuantity("P1"));
    }
}
