package org.vending_machine_entity.models;

public class SelectedItem {
    private Slot slot;
    private int count;

    public SelectedItem(Slot slot, int count) {
        this.slot = slot;
        this.count = count;
    }

    public Slot getSlot() {
        return slot;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
