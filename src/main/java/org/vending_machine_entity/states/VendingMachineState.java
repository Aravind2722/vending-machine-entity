package org.vending_machine_entity.states;

import org.vending_machine_entity.enums.Denomination;
import org.vending_machine_entity.models.RestockedItem;
import org.vending_machine_entity.models.SelectedItem;
import org.vending_machine_entity.models.VendingMachine;

public abstract class VendingMachineState {
    protected VendingMachine machine;
    public VendingMachineState(VendingMachine machine) {
        this.machine = machine;
    }

    public abstract void onSelect(SelectedItem selectedItem);
    public abstract void onDeselect(SelectedItem selectedItem);
    public abstract void onPayment(Denomination denomination);
    public abstract void onDispense();
    public abstract void onCancel();
    public abstract void onRestock(RestockedItem restockedItem);
}
