package org.vending_machine_entity.models;

import java.util.ArrayList;
import java.util.List;

public class ItemInventory {
    private List<Slot> slots;
    public ItemInventory() {
        this.slots = new ArrayList<>();
        for (char ch = 'A'; ch <= 'H'; ch++) {
            for (int num = 1; num <= 5; num++) {
                String slotNumber = String.valueOf(ch) + String.valueOf(num);
                this.slots.add(new Slot(slotNumber));
            }
        }
    }
    public List<Slot> getSlots() {
        return this.slots;
    }
}
