package org.vending_machine_entity.states;

import org.vending_machine_entity.enums.Denomination;
import org.vending_machine_entity.exceptions.InsufficientFundException;
import org.vending_machine_entity.exceptions.InsufficientItemException;
import org.vending_machine_entity.models.RestockedItem;
import org.vending_machine_entity.models.SelectedItem;
import org.vending_machine_entity.models.Slot;
import org.vending_machine_entity.models.VendingMachine;
import org.vending_machine_entity.strategies.BalanceAmountExtractionStrategy;
import org.vending_machine_entity.strategies.OptimalBalanceAmountExtractionStrategy;

import java.util.Map;

public class DispenseVendingMachineState extends VendingMachineState {
    private final BalanceAmountExtractionStrategy balanceAmountExtractionStrategy;
    public DispenseVendingMachineState(VendingMachine machine) {
        super(machine);
        this.balanceAmountExtractionStrategy = new OptimalBalanceAmountExtractionStrategy();
    }

    @Override
    public void onSelect(SelectedItem selectedItem) {
        throw new UnsupportedOperationException(
                "Please wait before selecting an item."
        );
    }

    @Override
    public void onDeselect(SelectedItem selectedItem) {
        throw new UnsupportedOperationException(
                "Cannot unselect an item, after payment."
        );
    }

    @Override
    public void onPayment(Denomination denomination) {
        throw new UnsupportedOperationException(
                "Cannot enter denomination, after payment."
        );
    }

    @Override
    public void onDispense() {
        Map<Denomination, Integer> balanceAmount;
        try {
            balanceAmount = this.balanceAmountExtractionStrategy.extractBalanceAmount(machine);
        } catch (InsufficientFundException e) {
            System.out.println(e.getMessage());
            dispenseAmount();
            this.machine.setState(new PaymentVendingMachineState(this.machine));
            return;
        }
//        dispenseAmount(balanceAmount);
        // dispenseAmount()
//              -> balanceAmount
//                  -> Reduce balance cash from cash inventory
//                  -> Add entered cash to cash inventory
//                  -> give back change
//                  -> Make entered cash to 0
//              -> entered Amount
//                  -> give back entered money
//                  -> Make entered cash to 0
        dispenseAmount(balanceAmount);
        dispenseItems();

        this.machine.setState(new IdleVendingMachineState(this.machine));
    }

    @Override
    public void onCancel() {
        throw new UnsupportedOperationException(
                "Cannot cancel while dispensing...!"
        );
    }

    @Override
    public void onRestock(RestockedItem restockedItem) {
        throw new UnsupportedOperationException(
                "Cannot restock while dispensing...!"
        );
    }

    void dispenseAmount() {
        System.out.println("Dispensing entered amount...");
        updateEnteredDenominations();
        System.out.println(this.machine.getEnteredDenominations());
        System.out.println("Please collect your amount...!");
    }

    void dispenseAmount(Map<Denomination, Integer> balanceAmount) {
        System.out.println("Dispensing balance amount...");
        updateCashInventory(balanceAmount);
        System.out.println(balanceAmount);
        System.out.println("Please collect the balance amount");
    }

    void  updateCashInventory(Map<Denomination, Integer> balanceAmount) {
        for (Map.Entry<Denomination, Integer> entry : balanceAmount
                .entrySet()) {
            this.machine.getCashInventory().setDenomination(
                    entry.getKey(),
                    this.machine.getCashInventory().getDenomination(entry.getKey()) - entry.getValue()
            );
        }
        updateCashInventory();
    }
    void updateCashInventory() {
        for (Map.Entry<Denomination, Integer> entry : this.machine.getEnteredDenominations().entrySet()) {
            this.machine.getCashInventory().setDenomination(
                    entry.getKey(),
                    this.machine.getCashInventory().getDenomination(entry.getKey()) + entry.getValue()
            );
        }
        updateEnteredDenominations();
    }

    void  updateEnteredDenominations() {
        this.machine.getEnteredDenominations().replaceAll((denomination, count) -> 0);
    }

    void dispenseItems() {
        System.out.println("Dispensing Items");
        updateItemInventory();
        for (SelectedItem selectedItem : this.machine.getSelectedItems()) {
            System.out.println(selectedItem.toString());
        }
        updateSelectedItems();
        System.out.println("Please collect your items. Have a nice day!");
    }

    void updateItemInventory() {
        for (SelectedItem selectedItem : this.machine.getSelectedItems()) {
            for (Slot slot : this.machine.getItemInventory().getSlots()) {
                if (selectedItem.getSlot().getNumber().equals(slot.getNumber())) {
                    slot.setQuantity(
                            slot.getQuantity() - selectedItem.getCount()
                    );
                }
            }
        }
    }

    void updateSelectedItems() {
        this.machine.getSelectedItems().clear();
    }
}
