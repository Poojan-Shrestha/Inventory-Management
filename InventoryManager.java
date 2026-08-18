package inventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Owns the products and their stock counts. Provides CRUD for products
 * and is the "Observable/Subject" in the Observer pattern: whenever a
 * product's quantity drops to zero, it notifies all registered observers
 * (e.g. InventoryManagementSystem) so they can react (alert, reorder, etc).
 */
public class InventoryManager implements Subject {

    private static final int OUT_OF_STOCK_THRESHOLD = 0;

    // id -> Product (metadata: name, price, brandId)
    private final Map<String, Product> productMap = new LinkedHashMap<>();
    // id -> quantity currently in stock  (matches diagram: ProductMap: Map<id,int>)
    private final Map<String, Integer> stockMap = new LinkedHashMap<>();

    private final List<Observer> observers = new ArrayList<>();

    // ---------- Observer pattern (Subject side) ----------

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String productId, String productName, int currentQuantity) {
        for (Observer observer : observers) {
            observer.update(productId, productName, currentQuantity);
        }
    }

    // ---------- CRUD ----------

    public Product createProduct(Product product, int initialQuantity) {
        if (productMap.containsKey(product.getId())) {
            throw new InventoryException("Product already exists: " + product.getId());
        }
        if (initialQuantity < 0) {
            throw new InventoryException("Initial quantity cannot be negative");
        }
        productMap.put(product.getId(), product);
        stockMap.put(product.getId(), initialQuantity);
        return product;
    }

    public Product findProduct(String id) {
        Product product = productMap.get(id);
        if (product == null) {
            throw new InventoryException("Product not found: " + id);
        }
        return product;
    }

    public Product updateProduct(String id, String newName, Double newPrice) {
        Product product = findProduct(id);
        if (newName != null) {
            product.setName(newName);
        }
        if (newPrice != null) {
            product.setPrice(newPrice);
        }
        return product;
    }

    public void deleteProduct(String id) {
        findProduct(id); // ensures it exists, throws otherwise
        productMap.remove(id);
        stockMap.remove(id);
    }

    // ---------- Stock management ----------

    public int getQuantity(String id) {
        findProduct(id);
        return stockMap.getOrDefault(id, 0);
    }

    /** Increases stock, e.g. on restock/replenishment. */
    public void addStock(String id, int quantity) {
        if (quantity <= 0) {
            throw new InventoryException("Quantity to add must be positive");
        }
        findProduct(id);
        stockMap.merge(id, quantity, Integer::sum);
    }

    /**
     * Decreases stock, e.g. on a sale or reported damage.
     * Notifies observers if the product becomes out of stock.
     */
    public void reduceStock(String id, int quantity) {
        if (quantity <= 0) {
            throw new InventoryException("Quantity to reduce must be positive");
        }
        Product product = findProduct(id);
        int current = stockMap.getOrDefault(id, 0);
        if (quantity > current) {
            throw new InventoryException("Insufficient stock for product: " + id);
        }
        int updated = current - quantity;
        stockMap.put(id, updated);

        if (updated <= OUT_OF_STOCK_THRESHOLD) {
            notifyObservers(id, product.getName(), updated);
        }
    }

    /** Returns names of all products currently out of stock. */
    public List<String> checkOutOfStock() {
        List<String> outOfStockNames = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : stockMap.entrySet()) {
            if (entry.getValue() <= OUT_OF_STOCK_THRESHOLD) {
                outOfStockNames.add(productMap.get(entry.getKey()).getName());
            }
        }
        return outOfStockNames;
    }

    public List<Product> listProducts() {
        return Collections.unmodifiableList(new ArrayList<>(productMap.values()));
    }
}
