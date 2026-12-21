package ru.hse.bondrisk.marketdata;

import ru.hse.bondrisk.contracts.BondModule;

public final class MarketDataModule implements BondModule {
    @Override
    public String name() {
        return "market-data";
    }
}
