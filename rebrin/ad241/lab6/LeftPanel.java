package rebrin.ad241.lab6;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

public class LeftPanel {

    public static VBox create() {
        VBox leftPanel = new VBox(10);
        leftPanel.setPadding(new Insets(10));

        // Група радіокнопок (Hex, Dec, Oct, Bin)
        ToggleGroup numberSystemGroup = new ToggleGroup();

        RadioButton hexRadio = new RadioButton("Hex");
        RadioButton decRadio = new RadioButton("Dec");
        RadioButton octRadio = new RadioButton("Oct");
        RadioButton binRadio = new RadioButton("Bin");

        hexRadio.setToggleGroup(numberSystemGroup);
        decRadio.setToggleGroup(numberSystemGroup);
        octRadio.setToggleGroup(numberSystemGroup);
        binRadio.setToggleGroup(numberSystemGroup);

        decRadio.setSelected(true);  // Dec за замовчуванням

        // Група режимів байтів
        ToggleGroup byteModeGroup = new ToggleGroup();

        RadioButton mode8 = new RadioButton("8 байт");
        RadioButton mode4 = new RadioButton("4 байта");
        RadioButton mode2 = new RadioButton("2 байта");
        RadioButton mode1 = new RadioButton("1 байт");

        mode8.setToggleGroup(byteModeGroup);
        mode4.setToggleGroup(byteModeGroup);
        mode2.setToggleGroup(byteModeGroup);
        mode1.setToggleGroup(byteModeGroup);

        mode8.setSelected(true);  // 8 байт за замовчуванням

        leftPanel.getChildren().addAll(
                hexRadio, decRadio, octRadio, binRadio,
                new Separator(),
                mode8, mode4, mode2, mode1
        );

        return leftPanel;
    }
}
