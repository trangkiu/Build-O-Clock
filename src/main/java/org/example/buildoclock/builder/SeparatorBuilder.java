package org.example.buildoclock.builder;

import javafx.geometry.Orientation;
import javafx.scene.control.Separator;

public class SeparatorBuilder {

    public static Separator createVerticalSeparator() {
        Separator separator = new Separator();
        separator.setOrientation(Orientation.VERTICAL);
        return separator;
    }

    public static Separator createHorizontalSeparator() {
        Separator separator = new Separator();
        separator.setOrientation(Orientation.HORIZONTAL);
        return separator;
    }
}