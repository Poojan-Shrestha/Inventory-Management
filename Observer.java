package inventory;

/**
 * Observer interface (Observer pattern).
 * Any class that wants to be notified about inventory events
 * (e.g. out-of-stock) implements this.
 */
public interface Observer {
    void update(String productId, String productName, int currentQuantity);
}
