package org.example.buildoclock.builder;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.example.buildoclock.ClockController;
import org.example.buildoclock.constant.CommonConstant;

import javax.imageio.ImageIO;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;

import static org.example.buildoclock.constant.CommonConstant.CANVAS_WIDTH;
import static org.example.buildoclock.constant.CommonConstant.IMG_WIDTH;

public class HBoxSavePane {
    private HBox optionPane;
    Button clearButton;
    Button saveButton;
    Button playButton;
    ObservableList<String> options = FXCollections.observableArrayList(
            "0",
            "1",
            "2",
            "3",
            "4",
            "5",
            "6",
            "7",
            "8",
            "9",
            ":",
            "pm",
            "am"
    );

    ComboBox<String> comboBox;
    GraphicsContext gc ;
    Canvas canvas;
    Stage window;

    public HBoxSavePane (GraphicsContext gc,Canvas canvas, Stage window){
        this.optionPane = new HBox();
        this.optionPane.setPrefHeight(60);
        this.optionPane.setSpacing(10);
        this.optionPane.setPadding(new Insets(10, 10, 10, 10));
        this.optionPane.setAlignment(Pos.CENTER_RIGHT);
        this.optionPane.getStyleClass().add("option-pane");

        this.gc = gc;
        this.canvas = canvas;
        this.window = window;
    }

    public void setComboBox() {
        this.comboBox  = new ComboBox<>(options);
        comboBox.setOnAction(event -> {
            String selectedOption = comboBox.getValue();
            // Check if there is any pic that's already saved
            String imgPath = "";
            if(selectedOption.equals(":")){
                imgPath = CommonConstant.dividePng;
            }else {
                imgPath = CommonConstant.imgMap.get(Integer.parseInt(selectedOption));
            }
            File file = new File(imgPath);
            Image image;
            if (file.exists()) {
                System.out.println("file exist");
                image = new Image(file.toURI().toString());
                ImageView imageView = new ImageView(image);
                gc.drawImage(image, 0, 0);
            }else{
                gc.setFill(Color.WHITE);
                gc.fillRect(0, 0, CommonConstant.CANVAS_WIDTH, CommonConstant.CANVAS_HEIGHT);
            }
        });
    }

    public void setClearButton() {
        this.clearButton = new Button("Clear");
        this.clearButton.setId("clearButton");
        clearButton.setOnAction(actionEvent -> {
            gc.setFill(Color.WHITE);
            gc.fillRect(0, 0, CommonConstant.CANVAS_WIDTH, CommonConstant.CANVAS_HEIGHT);
        });
    }

    public void setSaveButton() {
        this.saveButton = new Button("Save");
        saveButton.setId("saveButton");
        saveButton.setOnAction((e)->{
            savePng();
        });
    }

    public void setPlayButton() {
        this.playButton = new Button("Play");
        playButton.setId("playButton");
        playButton.setOnAction(e -> switchToClockScene());
    }

    public void initializeComponents() {
        setClearButton();
        setSaveButton();
        setComboBox();
        setPlayButton();
    }

    public void createHBoxSavePane(){
        this.optionPane.getChildren().addAll(
                this.comboBox,
                SeparatorBuilder.createVerticalSeparator(),
                this.clearButton,
                this.saveButton,
                this.playButton
        );
    }

    public HBox build(){
        initializeComponents();
        createHBoxSavePane();
        return this.optionPane;
    }

    public HBox getOptionPane() {
        return optionPane;
    }

    public void setOptionPane(HBox optionPane) {
        this.optionPane = optionPane;
    }

    public Button getClearButton() {
        return clearButton;
    }

    public void setClearButton(Button clearButton) {
        this.clearButton = clearButton;
    }

    public Button getSaveButton() {
        return saveButton;
    }

    public void setSaveButton(Button saveButton) {
        this.saveButton = saveButton;
    }

    public void savePng(){
        try {

            // get file name from dropdown
            String selectedOption = comboBox.getValue();
            if(selectedOption.equals(":")){
                selectedOption = "divide";
            }
            String filename = selectedOption + ".png";

            // Get the resource directory path
            File resourceDir = new File("src/main/resources/org/example/buildoclock/img/clock");

            // Create the directory if it doesn't exist
            if (!resourceDir.exists()) {
                resourceDir.mkdirs();
            }

            // Create the full file path
            File file = new File(resourceDir, filename);

            // Take a snapshot of the canvas
            WritableImage writableImage = new WritableImage(CommonConstant.IMG_WIDTH, CommonConstant.IMG_HEIGHT);
            canvas.snapshot(new SnapshotParameters(), writableImage);

            // Convert the JavaFX WritableImage to a AWT RenderedImage
            RenderedImage renderedImage = SwingFXUtils.fromFXImage(writableImage, null);

            // Write the image to the file using ImageIO
            ImageIO.write(renderedImage, "png", file);

            System.out.println("Image saved successfully: " + file.getAbsolutePath());
        } catch (IOException ex) {
            ex.printStackTrace();
            System.out.println("Error saving image: " + ex.getMessage());
        }
    }

    private void switchToClockScene() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/org/example/clock-view.fxml"));
            Scene clockScene = new Scene(fxmlLoader.load(), window.getScene().getWidth(), window.getScene().getHeight());

            // Apply the same retro CSS styling
            clockScene.getStylesheets().add(getClass().getResource("/org/example/buildoclock/css/style.css").toExternalForm());

            // Get the controller and pass the main window reference
            ClockController clockController = fxmlLoader.getController();
            clockController.setMainWindow(window);

            // Switch to clock scene in the same window
            window.setScene(clockScene);
            window.setTitle("Digital Clock - Build-O-Clock");

            System.out.println("Switched to clock scene successfully!");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error switching to clock scene: " + e.getMessage());
        }
    }
}
