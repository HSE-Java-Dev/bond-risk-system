package ru.hse.bondrisk;

import java.util.List;
import ru.hse.bondrisk.contracts.BondModule;
import ru.hse.bondrisk.creditrisk.CreditRiskModule;
import ru.hse.bondrisk.eventcalendar.EventCalendarModule;
import ru.hse.bondrisk.marketdata.MarketDataModule;
import ru.hse.bondrisk.portfolio.PortfolioModule;

public final class Main {
    static List<BondModule> modules() {
        return List.of(
                new MarketDataModule(),
                new PortfolioModule(),
                new CreditRiskModule(),
                new EventCalendarModule());
    }

    public static void main(String[] args) {
        System.out.println("Bond Risk System");
        modules().forEach(module -> System.out.println("  " + module.name()));
    }
}
