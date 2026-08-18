package inventory;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tracks damaged units per product. When cumulative damage for a
 * product crosses the configured threshold, check() flags it.
 * Damage also reduces usable stock via InventoryManager, which can
 * itself trigger the out-of-stock notification.
 */
public class Damage {

    private final Map<String, Integer> damageMap = new LinkedHashMap<>();
    private final int threshold;
    private final InventoryManager inventoryManager;

    public Damage(InventoryManager inventoryManager, int threshold) {
        this.inventoryManager = inventoryManager;
        this.threshold = threshold;
    }

    /** Records damaged units for a product and removes them from usable stock. */
    public void reportDamage(String id, int quantity) {
        if (quantity <= 0) {
            throw new InventoryException("Damage quantity must be positive");
        }
        damageMap.merge(id, quantity, Integer::sum);
        inventoryManager.reduceStock(id, quantity);
    }

    /** Returns names of products whose cumulative damage exceeds the threshold. */
    public java.util.List<String> check() {
        java.util.List<String> flagged = new java.util.ArrayList<>();
        for (Map.Entry<String, Integer> entry : damageMap.entrySet()) {
            if (entry.getValue() > threshold) {
                flagged.add(inventoryManager.findProduct(entry.getKey()).getName());
            }
        }
        return flagged;
    }
}
