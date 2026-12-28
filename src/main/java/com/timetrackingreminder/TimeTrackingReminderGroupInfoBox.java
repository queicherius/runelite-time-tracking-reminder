package com.timetrackingreminder;

import net.runelite.client.ui.overlay.infobox.InfoBox;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TimeTrackingReminderGroupInfoBox extends InfoBox {
    private final TimeTrackingReminderPlugin plugin;
    private final TimeTrackingReminderConfig config;

    TimeTrackingReminderGroupInfoBox(
            TimeTrackingReminderPlugin plugin,
            TimeTrackingReminderConfig config,
            BufferedImage image) {
        super(image, plugin);
        this.plugin = plugin;
        this.config = config;
    }

    @Override
    public String getTooltip() {
        List<TimeTrackingReminderInfoBox> ready = Arrays.stream(plugin.getReminderInfoBoxes())
                .filter(box -> box.getShouldShowInfoBox().getAsBoolean())
                .collect(Collectors.toList());
        if (ready.size() == 1) {
            return ready.get(0).getTooltip();
        }

        // The tooltip doesn't show newline characters so using comma instead
        return ready.stream()
                .map(TimeTrackingReminderInfoBox::getShortName)
                .collect(Collectors.joining(", ", "Your ", " are ready."));
    }

    @Override
    public String getText() {
        return config.customMessage();
    }

    @Override
    public Color getTextColor() {
        return Color.GREEN;
    }

    @Override
    public boolean render() {
        if (!plugin.showInfoboxInInstance() || !config.groupBoxesTogether()) {
            return false;
        }
        for (TimeTrackingReminderInfoBox box : plugin.getReminderInfoBoxes()) {
            if (box.getShouldShowInfoBox().getAsBoolean()) {
                return true;
            }
        }
        return false;
    }
}
