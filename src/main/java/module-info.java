module pl.gornik.menu {
    requires javafx.controls;
    requires javafx.fxml;


    opens pl.gornik.menu to javafx.fxml;
    exports pl.gornik.menu;
}