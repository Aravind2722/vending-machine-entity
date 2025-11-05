package org.vending_machine_entity.models;

public class Slot {
    private Item item;
    private String number;
    private int quantity;

    public Slot(String number) {
        this.number = number;
        this.quantity = 0;
    }

    public Item getItem() {
        return item;
    }

    public String getNumber() {
        return number;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
