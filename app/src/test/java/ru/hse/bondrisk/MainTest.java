package ru.hse.bondrisk;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import ru.hse.bondrisk.contracts.BondModule;

class MainTest {
    @Test
    void registersEachSubsystemOnce() {
        var names = Main.modules().stream().map(BondModule::name).sorted().toList();
        assertEquals(List.of("credit-risk", "event-calendar", "market-data", "portfolio"), names);
    }
}
