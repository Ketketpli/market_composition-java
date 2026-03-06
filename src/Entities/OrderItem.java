package Entities;

public class OrderItem {

    private Integer quantity;
    private Double price;

    private Product product;

    public OrderItem(Product product, Double price, Integer quantity) {
        this.price = price;
        this.quantity = quantity;
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Double subTotal() {
        return quantity * price;
    }

    public String toString() {
        return product + ", "
                + "Quantity: "
                + quantity
                + ", "
                + "Subtotal: $"
                + String.format("%.2f", subTotal());
    }
}
