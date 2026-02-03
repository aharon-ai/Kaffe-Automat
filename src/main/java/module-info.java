module com.kaffeeautomat.kaffeeautomatfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires java.sql;
    requires com.dlsc.formsfx;
    requires java.desktop; // Falls du das wirklich brauchst, sonst auch löschen

    opens com.kaffeeautomat to javafx.fxml;
    exports com.kaffeeautomat;
}