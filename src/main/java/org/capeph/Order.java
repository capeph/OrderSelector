package org.capeph;

public class Order {
    int id;
    Quantity quantity = new Quantity();
    Price price = new Price();

    public Order(int id, long quantity, long price) {
        this.id = id;
        this.quantity.setValue(quantity);
        this.price.setValue(price);
    }


    @Override
    public String toString() {
        return "Order{id=" + id + ", qty=" + quantity.getValue() + ", price=" + price.getValue() + "}";
    }

    public Quantity getQuantity() {
        return quantity;
    }

    public Price getPrice() {
        return price;
    }

}
