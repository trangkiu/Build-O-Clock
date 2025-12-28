module org.example.buildoclock {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;
    requires javafx.swing;
    requires javafx.graphics;


    opens org.example.buildoclock to javafx.fxml;
    exports org.example.buildoclock;
}