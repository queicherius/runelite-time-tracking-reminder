package com.timetrackingreminder;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TimeTrackingReminderGroupInfoBoxTest {
    private String tooltip(boolean contractReady, boolean birdsReady) {
        TimeTrackingReminderPlugin plugin = new TimeTrackingReminderPlugin() {
            @Override
            public TimeTrackingReminderInfoBox[] getReminderInfoBoxes() {
                return new TimeTrackingReminderInfoBox[] {
                        new TimeTrackingReminderInfoBox(this, null, "farming contract",
                                "Your farming contract is ready.", null, () -> contractReady),
                        new TimeTrackingReminderInfoBox(this, null, "bird houses",
                                "Your bird houses are ready.", null, () -> birdsReady)
                };
            }
        };
        return new TimeTrackingReminderGroupInfoBox(plugin, null, null).getTooltip();
    }

    @Test
    public void singleReminderUsesItsOwnTooltip() {
        assertEquals("Your farming contract is ready.", tooltip(true, false));
        assertEquals("Your bird houses are ready.", tooltip(false, true));
    }

    @Test
    public void multipleRemindersUseTheirShortNames() {
        assertEquals("Your farming contract, bird houses are ready.", tooltip(true, true));
    }
}
