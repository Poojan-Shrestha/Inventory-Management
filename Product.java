package inventory;

import java.util.Objects;

/**
 * Product entity: p_id, name, price, brand_id.
 * Quantity on hand is NOT stored here — it is tracked separately
 * by InventoryManager (Map<productId, quantity>), matching the
 * class diagram where InventoryManager owns "ProductMap: Map<id,int>".
 */
public class Product {
    private final String id;
    private String name;
    private double price;
    private final String brandId;

    public Product(String id, String name, double price, String brandId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.brandId = brandId;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getBrandId() {
        return brandId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return id.equals(product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Product{id='" + id + "', name='" + name + "', price=" + price
                + ", brandId='" + brandId + "'}";
    }
}
