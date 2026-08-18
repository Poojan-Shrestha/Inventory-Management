package inventory;

/**
 * Thrown for invalid inventory operations, e.g. selling more than
 * is in stock, or acting on a product that does not exist.
 */
public class InventoryException extends RuntimeException {
    public InventoryException(String message) {
        super(message);
    }
}
