package org.example.buildoclock;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.example.buildoclock.builder.HBoxDrawPane;
import org.example.buildoclock.builder.HBoxSavePane;

import static org.example.buildoclock.constant.CommonConstant.*;

public class DrawApplication extends Application {
    private Stage window;
    private static GraphicsContext gc;
    private static Canvas canvas;

    private static String TITLE = "Build-O-Clock";
    @Override
    public void start(Stage primaryStage) {
        window = primaryStage;
        window.setTitle(TITLE);
        window.setX(80);
        window.setY(50);
        window.setResizable(false);
        window.setOnCloseRequest(e -> {
            Platform.exit();
            System.exit(0);
        });
        BorderPane layout = new BorderPane();
        layout.setStyle("-fx-background-color: gray;");

        /* CANVAS */
        canvas = new Canvas(CANVAS_WIDTH, CANVAS_HEIGHT);
        canvas.getStyleClass().add("canvas");
        gc = canvas.getGraphicsContext2D();

        /* TOP PANE */
        HBoxDrawPane topDrawPane = new HBoxDrawPane(gc);
        topDrawPane.build();

        /* BOTTOM PANE */
        HBoxSavePane bottomSavePane = new HBoxSavePane(gc,canvas, window);
        bottomSavePane.build();

        layout.setTop(topDrawPane.getOptionPane());
        layout.setBottom(bottomSavePane.getOptionPane());

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, CANVAS_WIDTH, CANVAS_HEIGHT);
        gc.setStroke(topDrawPane.getColorSelection().getValue());
        gc.setFill(topDrawPane.getColorSelection().getValue());
        gc.setLineWidth(topDrawPane.getSizeSlider().getValue());

        setupDrawingHandlers(topDrawPane);


        layout.setCenter(canvas);

        Scene scene = new Scene(layout, SCENE_WIDTH, SCENE_HEIGHT, Color.GRAY);
        scene.getStylesheets().add(getClass().getResource("css/style.css").toExternalForm());
        window.setScene(scene);
        window.show();
    }


    private static void setupDrawingHandlers( HBoxDrawPane topDrawPane) {
        canvas.setOnMousePressed(mouseEvent -> {
            if (topDrawPane.getDrawButton().isSelected() && !topDrawPane.getEraseButton().isSelected()) {
                gc.beginPath();
                gc.lineTo(mouseEvent.getX(), mouseEvent.getY());
                gc.stroke();
            } else if (!topDrawPane.getDrawButton().isSelected() && topDrawPane.getEraseButton().isSelected()) {
                double currentSize = topDrawPane.getSizeSlider().getValue();
                Color currentFill = (Color) gc.getFill();
                gc.setFill(Color.WHITE);
                gc.fillRect(mouseEvent.getX() - currentSize / 2, mouseEvent.getY() - currentSize / 2, currentSize, currentSize);
                gc.setFill(currentFill);
            }
        });

        canvas.setOnMouseDragged(mouseEvent -> {
            if (topDrawPane.getDrawButton().isSelected() && !topDrawPane.getEraseButton().isSelected()) {
                gc.lineTo(mouseEvent.getX(), mouseEvent.getY());
                gc.stroke();
            } else if (!topDrawPane.getDrawButton().isSelected() && topDrawPane.getEraseButton().isSelected()) {
                double currentSize = topDrawPane.getSizeSlider().getValue();
                Color currentFill = (Color) gc.getFill();
                gc.setFill(Color.WHITE);
                gc.fillRect(mouseEvent.getX() - currentSize / 2, mouseEvent.getY() - currentSize / 2, currentSize, currentSize);
                gc.setFill(currentFill);
            }
        });
    }


    public static void main(String[] args) {
        launch(args);
    }

}
