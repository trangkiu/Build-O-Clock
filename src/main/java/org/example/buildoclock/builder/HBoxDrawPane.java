package org.example.buildoclock.builder;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import org.example.buildoclock.constant.CommonConstant;
import org.example.buildoclock.resource.ImageResource;


public class HBoxDrawPane implements HBoxPane {
    private HBox optionPane;
    ColorPicker colorSelection;
    Slider sizeSlider ;
    TextField sizeSliderTF;

    ToggleGroup group;

    RadioButton drawButton;
    RadioButton eraseButton;
    Button fillButton;

    GraphicsContext gc ;
    public HBoxDrawPane (GraphicsContext gc){
        this.optionPane = new HBox();
        this.optionPane.setPrefHeight(60);
        this.optionPane.setSpacing(10);
        this.optionPane.setPadding(new Insets(10, 10, 10, 10));
        this.optionPane.setAlignment(Pos.CENTER);
        this.optionPane.getStyleClass().add("option-pane");
        this.gc = gc;
    }

    public void setColorSelection(){
        this.colorSelection = new ColorPicker();
        this.colorSelection.setValue(Color.CORNFLOWERBLUE);
        this.colorSelection.setOnAction(actionEvent -> {
            gc.setFill(this.colorSelection.getValue());
            gc.setStroke(this.colorSelection.getValue());
        });
    }

    public void setSizeSlider(){
        this.sizeSlider = new Slider();
        sizeSlider.setMin(1);
        sizeSlider.setMax(20);
        sizeSlider.setValue(5);

        this.sizeSliderTF = new TextField();
        sizeSliderTF.setEditable(false);
        sizeSliderTF.setText(String.format("%.0f", sizeSlider.getValue()));
        sizeSliderTF.setPrefWidth(30);
        sizeSliderTF.setAlignment(Pos.CENTER);
        sizeSlider.valueProperty().addListener((observableValue, oldNumber, newNumber) -> {
            sizeSlider.setValue(newNumber.intValue());
            sizeSliderTF.setText(String.format("%.0f", sizeSlider.getValue()));
            gc.setLineWidth(sizeSlider.getValue());
        });
    }

    public void setToggleGroup() {
        this.group = new ToggleGroup();
        this.drawButton = new RadioButton("");
        this.drawButton.setGraphic(ImageResource.PEN_IV);
        this.drawButton.setToggleGroup(group);
        this.drawButton.setSelected(true);
        this.eraseButton = new RadioButton("");
        this.eraseButton.setGraphic(ImageResource.ERASER_IV);
        this.eraseButton.setToggleGroup(group);
    }

    public void setFillButton() {
        this.fillButton = new Button("Fill");
        fillButton.setId("fillButton");
        fillButton.setOnAction(actionEvent -> {
            gc.setFill(this.colorSelection.getValue());
            gc.fillRect(0, 0, CommonConstant.CANVAS_WIDTH, CommonConstant.CANVAS_HEIGHT);
        });

    }

    public void initializeComponents() {
        setColorSelection();
        setSizeSlider();
        setToggleGroup();
        setFillButton();
    }

    public HBox build() {
        initializeComponents();
        createHBoxDrawPane();
        return optionPane;
    }

    public void createHBoxDrawPane(){
        this.optionPane.getChildren().addAll(
                this.colorSelection,
                SeparatorBuilder.createVerticalSeparator(),
                this.sizeSlider,
                this.sizeSliderTF,
                this.drawButton,
                this.eraseButton,
                SeparatorBuilder.createVerticalSeparator(),
                this.fillButton
        );
    }

    public HBox getOptionPane() {
        return optionPane;
    }

    public ColorPicker getColorSelection() {
        return colorSelection;
    }

    public Slider getSizeSlider() {
        return sizeSlider;
    }

    public RadioButton getEraseButton() {
        return eraseButton;
    }

    public ToggleGroup getGroup() {
        return group;
    }

    public RadioButton getDrawButton() {
        return drawButton;
    }

    public Button getFillButton() {
        return fillButton;
    }
}
