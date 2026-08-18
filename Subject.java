package inventory;

/**
 * Subject / Observable interface (Observer pattern).
 * The InventoryManager implements this so it can broadcast
 * stock events (like "out of stock") to interested listeners.
 */
public interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String productId, String productName, int currentQuantity);
}
