package inventory;

/**
 * Top-level system that owns an InventoryManager and subscribes to it
 * as an Observer. This is where "notify for out of stock" is handled -
 * in a real system this could email/page a purchasing team, raise a
 * dashboard alert, trigger an auto-reorder, etc. Here it just logs.
 */
public class InventoryManagementSystem implements Observer {

    private final InventoryManager inventoryManager;

    public InventoryManagementSystem(InventoryManager inventoryManager) {
        this.inventoryManager = inventoryManager;
        this.inventoryManager.addObserver(this);
    }

    public InventoryManager getInventoryManager() {
        return inventoryManager;
    }

    @Override
    public void update(String productId, String productName, int currentQuantity) {
        System.out.println("[ALERT] Product OUT OF STOCK -> id=" + productId
                + ", name=" + productName + ", quantity=" + currentQuantity);
        // Hook point: send email/Slack notification, trigger reorder workflow, etc.
    }
}
