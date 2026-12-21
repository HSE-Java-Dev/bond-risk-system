package ru.hse.bondrisk.creditrisk;

import ru.hse.bondrisk.contracts.BondModule;

public final class CreditRiskModule implements BondModule {
    @Override
    public String name() {
        return "credit-risk";
    }
}
