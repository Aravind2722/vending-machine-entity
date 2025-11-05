package org.vending_machine_entity.models;

import org.vending_machine_entity.enums.Denomination;
import org.vending_machine_entity.states.IdleVendingMachineState;
import org.vending_machine_entity.states.PaymentVendingMachineState;
import org.vending_machine_entity.states.VendingMachineState;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VendingMachine {
    private final ItemInventory itemInventory;
    private final CashInventory cashInventory;
    private List<SelectedItem> selectedItems;
    private Map<Denomination, Integer> enteredDenominations;
    private VendingMachineState state;
    private static VendingMachine instance;

    public static VendingMachine getInstance() {
        if (instance == null) {
            instance = new VendingMachine();
        }
        return instance;
    }
    private VendingMachine() {
        this.itemInventory = new ItemInventory();
        this.cashInventory = new CashInventory();
        this.selectedItems = new ArrayList<>();
        this.enteredDenominations = new HashMap<>();
        for (Denomination denomination : Denomination.values()) {
            this.enteredDenominations.put(denomination, 0);
        }
        this.state = new IdleVendingMachineState(this);
    }

    public void setState(VendingMachineState state) {
        this.state = state;
    }
    public VendingMachineState getState() {
        return this.state;
    }

    public Map<Denomination, Integer> getEnteredDenominations() {
        return this.enteredDenominations;
    }

    public CashInventory getCashInventory() {
        return cashInventory;
    }

    public ItemInventory getItemInventory() {
        return this.itemInventory;
    }

    public List<SelectedItem> getSelectedItems() {
        return this.selectedItems;
    }

    public void selectItem(SelectedItem selectedItem) {
        this.state.onSelect(selectedItem);
    }

    public void acceptPayment(Denomination denomination) {
        this.state.onPayment(denomination);
    }

    public void dispense() {
        this.state.onDispense();
    }

    public void restock(RestockedItem restockedItem) {
        this.state.onRestock(restockedItem);
    }


    public int calculateTotalAmountEntered() {
        return this.enteredDenominations
                .entrySet()
                .stream()
                .mapToInt(e -> e.getKey().getValue() * e.getValue())
                .sum();
    }

    public int calculateTotalAmountToBePaid() {
        return this.selectedItems
                .stream()
                .mapToInt(si -> si.getSlot().getItem().getPrice() * si.getCount())
                .sum();
    }


    // done till dispensing,
    // To do:
    // 1. balance calculation strategy
    // onCancelMethod()
    // Add on: deselect method();
    // restock machine method();

}
