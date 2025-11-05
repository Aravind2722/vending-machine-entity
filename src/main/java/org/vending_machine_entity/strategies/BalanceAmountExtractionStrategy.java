package org.vending_machine_entity.strategies;

import org.vending_machine_entity.enums.Denomination;
import org.vending_machine_entity.exceptions.InsufficientFundException;
import org.vending_machine_entity.models.VendingMachine;

import java.util.Map;

public interface BalanceAmountExtractionStrategy {
    Map<Denomination, Integer> extractBalanceAmount(VendingMachine machine) throws InsufficientFundException;
}
