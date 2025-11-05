package org.vending_machine_entity.states;

import org.vending_machine_entity.enums.Denomination;
import org.vending_machine_entity.exceptions.IncompletePaymentException;
import org.vending_machine_entity.models.RestockedItem;
import org.vending_machine_entity.models.SelectedItem;
import org.vending_machine_entity.models.VendingMachine;

public class PaymentVendingMachineState extends VendingMachineState {
    public PaymentVendingMachineState(VendingMachine machine) {
        super(machine);
    }

    @Override
    public void onSelect(SelectedItem selectedItem) {
        throw new UnsupportedOperationException("Cannot select during payment. Please complete payment first.");
    }

    @Override
    public void onDeselect(SelectedItem selectedItem) {
        throw new UnsupportedOperationException("Cannot deselect during payment. Please complete payment or cancel transaction.");
    }

    @Override
    public void onPayment(Denomination denomination) {
        this.machine.getEnteredDenominations().put(
                denomination,
                this.machine.getEnteredDenominations().getOrDefault(denomination, 0) + 1
        );
        System.out.println(denomination.getValue() + " rupee denomination entered.");
    }

    @Override
    public void onDispense() {
        int totalAmountEntered = this.machine.calculateTotalAmountEntered();
        int totalAmountToBePaid = this.machine.calculateTotalAmountToBePaid();
        if (totalAmountToBePaid > totalAmountEntered) {
            throw new IncompletePaymentException(
                    "Please enter the remaining amount " + (totalAmountToBePaid - totalAmountEntered)
            );
        }
        this.machine.setState(new DispenseVendingMachineState(this.machine));

    }

    @Override
    public void onCancel() {
        System.out.println("Cancelling payment...");
        dispenseAmount();
        this.machine.setState(new IdleVendingMachineState(this.machine));
        System.out.println("Payment cancelled.");
    }

    @Override
    public void onRestock(RestockedItem restockedItem) {
        throw new UnsupportedOperationException(
                "Cannot restock during payment. Please complete payment first...!"
        );
    }

    void dispenseAmount() {
        System.out.println("Dispensing entered amount...");
        updateEnteredDenominations();
        System.out.println(this.machine.getEnteredDenominations());
        System.out.println("Please collect your amount...!");
    }

    void  updateEnteredDenominations() {
        this.machine.getEnteredDenominations().replaceAll((denomination, count) -> 0);
    }

}
