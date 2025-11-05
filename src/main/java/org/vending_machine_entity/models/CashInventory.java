package org.vending_machine_entity.models;

import org.vending_machine_entity.enums.Denomination;

import java.util.HashMap;
import java.util.Map;

public class CashInventory {
    private Map<Denomination, Integer> denominationStock;
    public CashInventory() {
        denominationStock = new HashMap<>();
        for  (Denomination denomination : Denomination.values()) {
            denominationStock.put(denomination, 0);
        }
    }

    public int getDenomination(Denomination denomination) {
        return this.denominationStock.getOrDefault(denomination, 0);
    }

    public void setDenomination(Denomination denomination, int amount) {
        this.denominationStock.put(denomination, Math.max(amount, 0));
    }
}
