package level01.exercise03;

import javax.swing.plaf.PanelUI;

public enum ColorfullLevel {
    LOW("Green"),
    MEDIUM("Yellow"),
    HIGH("Purple");

    private final String colorName;

    ColorfullLevel(String colorName) {
        this.colorName = colorName;

    }

    public String getColor() {
        return colorName;

    }

}
