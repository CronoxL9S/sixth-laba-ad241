package rebrin.ad241.lab6;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

public class RightPanel {

    public static VBox create() {
        VBox rightPanel = new VBox(10);
        rightPanel.setPadding(new Insets(10));
        rightPanel.setPrefWidth(250);
        rightPanel.setStyle("-fx-border-color: gray; -fx-border-width: 1;");

        Label title = new Label("Виберіть значення для обчислення");
        title.setWrapText(true);

        ComboBox<String> calcTypeCombo = new ComboBox<>();
        calcTypeCombo.getItems().addAll(
                "Регулярний платіж",
                "Вартість оренди",
                "Термін оренди",
                "Річна зарплата",
                "Залишкова вартість",
                "Процентна ставка (%)"
        );
        calcTypeCombo.setValue("Регулярний платіж");
        calcTypeCombo.setMaxWidth(Double.MAX_VALUE);

        // Поля для введення
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(5);

        Label label1 = new Label("Вартість оренди");
        TextField field1 = new TextField("Введення значення");

        Label label2 = new Label("Термін оренди");
        TextField field2 = new TextField("Введення значення");

        Label label3 = new Label("Річна зарплата");
        TextField field3 = new TextField("ВВведення значення");

        Label label4 = new Label("Залишкова вартість");
        TextField field4 = new TextField("Введення значення");

        Label label5 = new Label("Процентна ставка (%)");
        TextField field5 = new TextField("Введення значення");

        inputGrid.add(label1, 0, 0);
        inputGrid.add(field1, 1, 0);
        inputGrid.add(label2, 0, 1);
        inputGrid.add(field2, 1, 1);
        inputGrid.add(label3, 0, 2);
        inputGrid.add(field3, 1, 2);
        inputGrid.add(label4, 0, 3);
        inputGrid.add(field4, 1, 3);
        inputGrid.add(label5, 0, 4);
        inputGrid.add(field5, 1, 4);

        Button calculateBtn = new Button("Обчислити");
        calculateBtn.setMaxWidth(Double.MAX_VALUE);

        rightPanel.getChildren().addAll(
                title,
                calcTypeCombo,
                new Separator(),
                inputGrid,
                calculateBtn
        );

        return rightPanel;
    }
}
