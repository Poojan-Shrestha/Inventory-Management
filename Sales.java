package inventory;

/**
 * Handles selling and delisting products. Delegates all stock
 * mutation to InventoryManager so out-of-stock notification stays
 * centralized in one place.
 */
public class Sales {

    private final InventoryManager inventoryManager;

    public Sales(InventoryManager inventoryManager) {
        this.inventoryManager = inventoryManager;
    }

    /** Sells one unit of the product, reducing stock by 1. */
    public int sellProduct(String id) {
        return sellProduct(id, 1);
    }

    public int sellProduct(String id, int quantity) {
        inventoryManager.reduceStock(id, quantity);
        return inventoryManager.getQuantity(id);
    }

    public void deleteProduct(String id) {
        inventoryManager.deleteProduct(id);
    }
}
