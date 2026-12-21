package ru.hse.bondrisk.eventcalendar;

import ru.hse.bondrisk.contracts.BondModule;

public final class EventCalendarModule implements BondModule {
    @Override
    public String name() {
        return "event-calendar";
    }
}
