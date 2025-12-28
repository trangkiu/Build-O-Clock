package org.example.buildoclock;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DrawController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
