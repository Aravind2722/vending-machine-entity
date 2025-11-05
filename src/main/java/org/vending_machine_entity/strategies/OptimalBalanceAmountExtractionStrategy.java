package org.vending_machine_entity.strategies;

import org.vending_machine_entity.enums.Denomination;
import org.vending_machine_entity.exceptions.InsufficientFundException;
import org.vending_machine_entity.models.VendingMachine;

import java.util.*;
import java.util.stream.Collectors;

public class OptimalBalanceAmountExtractionStrategy implements BalanceAmountExtractionStrategy {

    @Override
    public Map<Denomination, Integer> extractBalanceAmount(VendingMachine machine) throws InsufficientFundException {
        List<Denomination> sortedDenominations = Arrays.stream(Denomination.values())
                .sorted(Comparator.comparingInt(Denomination::getValue).reversed())
                .toList();

        int amountPaid = machine.calculateTotalAmountEntered();
        int amountToBePaid = machine.calculateTotalAmountToBePaid();
        int balanceAmount = amountPaid - amountToBePaid;

        Map<Denomination, Integer> balances = new HashMap<>();

        int denominationPointer = 0;
        Denomination denomination = sortedDenominations.get(denominationPointer++);

        while (balanceAmount > 0 && denominationPointer < sortedDenominations.size()) {
            if (machine.getCashInventory().getDenomination(denomination) != 0) {
                int count = balanceAmount /  denomination.getValue();
                balanceAmount = balanceAmount % denomination.getValue();
                balances.put(denomination, count);
            }
            denomination = sortedDenominations.get(denominationPointer++);
        }
        if (balanceAmount > 0) throw new InsufficientFundException(
                "Insufficient fund available at the moment, please try again."
        );
        return balances;
    }

}
