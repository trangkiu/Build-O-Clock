package org.example.buildoclock;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.buildoclock.builder.HBoxDrawPane;
import org.example.buildoclock.builder.HBoxSavePane;
import org.example.buildoclock.constant.CommonConstant;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import static java.util.Map.entry;
import static org.example.buildoclock.constant.CommonConstant.dividePng;

public class ClockController implements Initializable {
    @FXML
    private Label welcomeText;
    @FXML
    private HBox clock ;

    private Timeline timeline;
    private Stage mainWindow;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        startDigitalClock();

    }

    public void setMainWindow(Stage mainWindow) {
        this.mainWindow = mainWindow;




    }

    private void startDigitalClock() {
        updateClock();
        timeline = new Timeline(
            new KeyFrame(Duration.seconds(60), e -> updateClock())
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void updateClock() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println("Hour : " + formatter + " minute : " + now.getMinute());
        int hour = now.getHour();
        int minute = now.getMinute();
        int hourSt = 0, hourNd = 0, minuteSt = 0, minuteNd = 0;
        hourNd = hour % 10;
        minuteNd = minute % 10;
        if (hour >= 10) {
            hourSt = hour / 10;
        }
        if (minute >= 10) {
            minuteSt = minute / 10;
        }
        System.out.println("Hour each : " + hourSt + " , : " + hourNd);
        System.out.println("Minute each : " + minuteSt + " , : " + minuteNd);
        String[] imgArr = {CommonConstant.imgMap.get(hourSt),
                CommonConstant.imgMap.get(hourNd),
                CommonConstant.dividePng,
                CommonConstant.imgMap.get(minuteSt),
                CommonConstant.imgMap.get(minuteNd)};

        // Clear previous clock display
        clock.getChildren().clear();

        // Create images from imgArr and add to clock VBox
        for (String imgPath : imgArr) {
            if (imgPath != null) {
                StackPane pane = new StackPane();
                try {
                    File file = new File(imgPath);
                    Image image;

                    if (file.exists()) {
                        image = new Image(file.toURI().toString());

                    } else {
                        // Use empty image if the specified image doesn't exist
                        File emptyFile = new File(CommonConstant.emptyPng);
                        image = new Image(emptyFile.toURI().toString());
                    }

                    ImageView imageView = new ImageView(image);
                    if(imgPath.equals(dividePng)){
                        FadeTransition fadeTransition = new FadeTransition(Duration.seconds(1.0), imageView);
                        fadeTransition.setFromValue(1.0);
                        fadeTransition.setToValue(0.3);
                        fadeTransition.setCycleCount(Animation.INDEFINITE);
                        fadeTransition.setAutoReverse(true);
                        fadeTransition.play();
                    }
                    imageView.setFitWidth(CommonConstant.IMG_WIDTH);
                    imageView.setFitHeight(CommonConstant.IMG_HEIGHT);
                    imageView.setPreserveRatio(true);

                    pane.setAlignment(Pos.CENTER);
                    pane.getChildren().add(imageView);
                } catch (Exception e) {

                }

                clock.getChildren().add(pane);
            }
        }
    }

    @FXML
    protected void onBackButtonClick() {
        if (timeline != null) {
            timeline.stop();
        }
        returnToMainScene();
    }


    private void returnToMainScene() {
        try {
            // Recreate the main drawing scene programmatically (same as DrawApplication)
            BorderPane layout = new BorderPane();
            layout.setStyle("-fx-background-color: gray;");

            // Create canvas
            Canvas canvas = new Canvas(
                CommonConstant.CANVAS_WIDTH,
                CommonConstant.CANVAS_HEIGHT
            );
            canvas.getStyleClass().add("canvas");
            GraphicsContext gc = canvas.getGraphicsContext2D();

            // Create top and bottom panes
            HBoxDrawPane topDrawPane = new HBoxDrawPane(gc);
            topDrawPane.build();

            HBoxSavePane bottomSavePane = new HBoxSavePane(gc, canvas, mainWindow);
            bottomSavePane.build();

            layout.setTop(topDrawPane.getOptionPane());
            layout.setBottom(bottomSavePane.getOptionPane());

            // Initialize canvas
            gc.setFill(Color.WHITE);
            gc.fillRect(0, 0, CommonConstant.CANVAS_WIDTH, CommonConstant.CANVAS_HEIGHT);
            gc.setStroke(topDrawPane.getColorSelection().getValue());
            gc.setFill(topDrawPane.getColorSelection().getValue());
            gc.setLineWidth(topDrawPane.getSizeSlider().getValue());

            setupDrawingHandlers(canvas, topDrawPane, gc);

            layout.setCenter(canvas);

            Scene mainScene = new Scene(layout,
                CommonConstant.SCENE_WIDTH,
                CommonConstant.SCENE_HEIGHT,
                Color.GRAY
            );
            mainScene.getStylesheets().add(getClass().getResource("css/style.css").toExternalForm());

            // Switch back to main scene
            mainWindow.setScene(mainScene);
            mainWindow.setTitle("Build-O-Clock");

            System.out.println("Returned to main scene successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error returning to main scene: " + e.getMessage());
        }
    }

    private void setupDrawingHandlers(Canvas canvas, HBoxDrawPane topDrawPane, GraphicsContext gc) {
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
}
