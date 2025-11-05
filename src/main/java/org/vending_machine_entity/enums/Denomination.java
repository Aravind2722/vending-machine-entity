package org.vending_machine_entity.enums;

public enum Denomination {

    // 1. Define the enum instances, calling the constructor for each
    ONE(1),
    TWO(2),
    FIVE(5),
    TEN(10),
    TWENTY(20),
    FIFTY(50),
    HUNDRED(100),
    TWO_HUNDRED(200),
    FIVE_HUNDRED(500); // Semicolon is required here to separate the instances from other class members

    // 2. Add the private field to store the number
    private final int value;

    // 3. Add a constructor to set the value
    // (Enum constructors are implicitly private)
    Denomination(int value) {
        this.value = value;
    }

    // 4. Add a public getter to access the value
    public int getValue() {
        return value;
    }
}