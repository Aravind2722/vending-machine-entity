package org.vending_machine_entity.states;

import org.vending_machine_entity.enums.Denomination;
import org.vending_machine_entity.models.RestockedItem;
import org.vending_machine_entity.models.SelectedItem;
import org.vending_machine_entity.models.Slot;
import org.vending_machine_entity.models.VendingMachine;

public class RestockVendingMachineState extends VendingMachineState {
    public RestockVendingMachineState(VendingMachine machine) {
        super(machine);
    }

    @Override
    public void onSelect(SelectedItem selectedItem) {
        throw new UnsupportedOperationException("Cannot select items while restocking machine!");
    }

    @Override
    public void onDeselect(SelectedItem selectedItem) {
        throw new UnsupportedOperationException("Cannot deselect items while restocking machine!");
    }

    @Override
    public void onPayment(Denomination denomination) {
        throw new UnsupportedOperationException("Cannot pay while restocking machine!");
    }

    @Override
    public void onDispense() {
        throw new UnsupportedOperationException("Cannot dispense while restocking machine!");
    }

    @Override
    public void onCancel() {
        throw new UnsupportedOperationException("Cannot cancel while restocking machine!");
    }

    public void onRestock(RestockedItem restockedItem) {
        for (Slot slot : this.machine.getItemInventory().getSlots()) {
            if (restockedItem.getSlot().getNumber().equals(slot.getNumber())) {
                if (!restockedItem.getSlot().getItem().getName().equals(slot.getItem().getName())) {
                    throw new UnsupportedOperationException(
                            "Item: " + restockedItem.getSlot().getItem().getName() + "cannot be placed at slot:  " + slot.getItem().getName()
                    );
                }
                slot.setQuantity(
                        slot.getQuantity() + restockedItem.getQuantity()
                );
            }
        }
        System.out.println("Item: " + restockedItem.getSlot().getItem().getName() + " * " + restockedItem.getQuantity() + " has been restocked!");
    }
}
