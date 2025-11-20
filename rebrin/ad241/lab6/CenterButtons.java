package rebrin.ad241.lab6;

import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

public class CenterButtons {

    // Внутрішній клас для кнопки
    private static class MyButton extends Button {
        MyButton(String text) {
            super(text);
            this.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            this.setPrefSize(60, 40);
        }
    }

    public static GridPane create() {
        GridPane pane = new GridPane();
        pane.setHgap(5);
        pane.setVgap(5);
        pane.setPadding(new Insets(10));

        // 1-й ряд
        pane.add(new MyButton("Mod"), 0, 0);
        pane.add(new MyButton("A"), 3, 0);
        pane.add(new MyButton("MC"), 4, 0);
        pane.add(new MyButton("MR"), 5, 0);
        pane.add(new MyButton("MS"), 6, 0);
        pane.add(new MyButton("M+"), 7, 0);
        pane.add(new MyButton("M-"), 8, 0);

        // 2-й ряд
        pane.add(new MyButton("("), 0, 1);
        pane.add(new MyButton(")"), 1, 1);
        pane.add(new MyButton("B"), 3, 1);
        pane.add(new MyButton("←"), 4, 1);
        pane.add(new MyButton("CE"), 5, 1);
        pane.add(new MyButton("C"), 6, 1);
        pane.add(new MyButton("±"), 7, 1);
        pane.add(new MyButton("√"), 8, 1);

        // 3-й ряд
        pane.add(new MyButton("RoL"), 0, 2);
        pane.add(new MyButton("RoR"), 1, 2);
        pane.add(new MyButton("C"), 3, 2);
        pane.add(new MyButton("7"), 4, 2);
        pane.add(new MyButton("8"), 5, 2);
        pane.add(new MyButton("9"), 6, 2);
        pane.add(new MyButton("/"), 7, 2);
        pane.add(new MyButton("%"), 8, 2);

        // 4-й ряд
        pane.add(new MyButton("Or"), 0, 3);
        pane.add(new MyButton("Xor"), 1, 3);
        pane.add(new MyButton("D"), 3, 3);
        pane.add(new MyButton("4"), 4, 3);
        pane.add(new MyButton("5"), 5, 3);
        pane.add(new MyButton("6"), 6, 3);
        pane.add(new MyButton("*"), 7, 3);
        pane.add(new MyButton("1/x"), 8, 3);

        // 5-й ряд
        pane.add(new MyButton("Lsh"), 0, 4);
        pane.add(new MyButton("Rsh"), 1, 4);
        pane.add(new MyButton("E"), 3, 4);
        pane.add(new MyButton("1"), 4, 4);
        pane.add(new MyButton("2"), 5, 4);
        pane.add(new MyButton("3"), 6, 4);
        pane.add(new MyButton("-"), 7, 4);
        pane.add(new MyButton("="), 8, 4, 1, 2);  // 2 ряди

        // 6-й ряд
        pane.add(new MyButton("Not"), 0, 5);
        pane.add(new MyButton("And"), 1, 5);
        pane.add(new MyButton("F"), 3, 5);
        pane.add(new MyButton("0"), 4, 5, 2, 1);  // 2 колонки
        pane.add(new MyButton(","), 6, 5);
        pane.add(new MyButton("+"), 7, 5);

        // Налаштування колонок
        for (int i = 0; i < 9; i++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setHgrow(Priority.ALWAYS);
            cc.setFillWidth(true);
            pane.getColumnConstraints().add(cc);
        }

        return pane;
    }
}
