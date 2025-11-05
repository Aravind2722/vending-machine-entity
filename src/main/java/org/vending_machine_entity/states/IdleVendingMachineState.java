package org.vending_machine_entity.states;

import org.vending_machine_entity.enums.Denomination;
import org.vending_machine_entity.exceptions.InsufficientItemException;
import org.vending_machine_entity.models.RestockedItem;
import org.vending_machine_entity.models.SelectedItem;
import org.vending_machine_entity.models.Slot;
import org.vending_machine_entity.models.VendingMachine;

import java.util.ArrayList;
import java.util.List;

public class IdleVendingMachineState extends VendingMachineState{

    public IdleVendingMachineState(VendingMachine machine) {
        super(machine);
    }

    @Override
    public void onSelect(SelectedItem selectedItem) {
        System.out.println("Selecting Item.....");
        for (Slot slot : this.machine.getItemInventory().getSlots()) {
            if (slot.getNumber().equals(selectedItem.getSlot().getNumber())) {
                if (slot.getQuantity() < selectedItem.getCount()) {
                    throw new InsufficientItemException(
                            "Item: " + selectedItem.getSlot().getItem().getName() + " is insufficient!"
                    );
                }
            }
        }
        this.machine.getSelectedItems().add(selectedItem);
        System.out.println("Item: " + selectedItem.getSlot().getItem().getName() + " selected!");
        displayTotalAmount();
    }

    @Override
    public void onDeselect(SelectedItem deselectedItem) {
        if (this.machine.getSelectedItems().isEmpty()) {
            throw new UnsupportedOperationException(
                    "No items selected yet!"
            );
        }
        List<SelectedItem> emptySelectedItems = new ArrayList<>();
        for (SelectedItem selectedItem : this.machine.getSelectedItems()) {
            if (selectedItem.getSlot().getNumber().equals(deselectedItem.getSlot().getNumber())) {
                int minimumCount = Math.min(selectedItem.getCount(), deselectedItem.getCount());

                selectedItem.setCount(selectedItem.getCount() - minimumCount);
                deselectedItem.setCount(deselectedItem.getCount() - minimumCount);

                if (selectedItem.getCount() == 0) emptySelectedItems.add(selectedItem);
            }
        }
        for (SelectedItem emptySelectedItem : emptySelectedItems) {
            this.machine.getSelectedItems().remove(emptySelectedItem);
        }

        System.out.println("Item: " + deselectedItem.getSlot().getItem().getName() + " * " + deselectedItem.getCount()+ " deselected!");
    }

    @Override
    public void onPayment(Denomination denomination) {
        if (this.machine.getSelectedItems().isEmpty()) {
            throw new UnsupportedOperationException(
                    "No items selected. Select items and try again."
            );
        }
        this.machine.setState(new PaymentVendingMachineState(this.machine));
        this.machine.getState().onPayment(denomination);
    }

    @Override
    public void onDispense() {
        throw new UnsupportedOperationException("Cannot dispense items before payment, Kindly pay for the items first");
    }

    @Override
    public void onCancel() {
        System.out.println("Cancelling items...");
        this.machine.getSelectedItems().clear();
        System.out.println("Items canceled: " +  this.machine.getSelectedItems().size());
    }

    @Override
    public void onRestock(RestockedItem restockedItem) {
        if (!this.machine.getSelectedItems().isEmpty()) {
            throw new UnsupportedOperationException(
                    "Cannot restock items before payment, Kindly pay or cancel the items first!"
            );
        }
        this.machine.setState(new RestockVendingMachineState(this.machine));
        this.machine.getState().onRestock(restockedItem);
    }

    private void displayTotalAmount() {
      System.out.println("Total amount: " + this.machine.calculateTotalAmountToBePaid());
    }
}
