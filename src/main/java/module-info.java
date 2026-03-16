module com.kaffeeautomat.kaffeeautomatfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires java.net.http;
    requires com.dlsc.formsfx;
    requires java.desktop; // Falls du das wirklich brauchst, sonst auch löschen
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;

    opens com.kaffeeautomat to javafx.fxml;
    exports com.kaffeeautomat;
}
