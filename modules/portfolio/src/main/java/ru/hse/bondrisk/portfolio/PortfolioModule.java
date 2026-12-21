package ru.hse.bondrisk.portfolio;

import ru.hse.bondrisk.contracts.BondModule;

public final class PortfolioModule implements BondModule {
    @Override
    public String name() {
        return "portfolio";
    }
}
