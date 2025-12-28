package org.example.buildoclock.resource;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ImageResource {
    private static Image PEN = new Image(ImageResource.class.getResourceAsStream("/org/example/buildoclock/img/icons8-pen-30.png"));
    private static Image ERASER = new Image(ImageResource.class.getResourceAsStream("/org/example/buildoclock/img/icons8-eraser-30.png"));

    public static ImageView PEN_IV = setIV(PEN);
    public static ImageView ERASER_IV = setIV(ERASER);


    public static ImageView setIV(Image img) {
        ImageView iv = new ImageView(img);
        iv.setFitWidth(20);
        iv.setFitHeight(20);
        return iv;
    }



}
