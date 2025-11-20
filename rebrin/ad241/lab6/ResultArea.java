package rebrin.ad241.lab6;

import javafx.scene.control.TextArea;
import javafx.scene.text.Font;

public class ResultArea {

    public static TextArea create() {
        TextArea resultArea = new TextArea("0");
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", 40));
        resultArea.setPrefHeight(150);
        resultArea.setStyle(
                "-fx-control-inner-background: #FFFFFF;" +
                        "-fx-text-alignment: right;"
        );

        return resultArea;
    }
}
