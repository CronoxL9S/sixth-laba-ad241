package rebrin.ad241.lab6;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;

public class CalcMenuBar {

    public static MenuBar create() {
        MenuBar menuBar = new MenuBar();

        Menu view = new Menu("Вид");
        Menu edit = new Menu("Правка");
        Menu help = new Menu("Справка");

        menuBar.getMenus().addAll(view, edit, help);

        return menuBar;
    }
}
