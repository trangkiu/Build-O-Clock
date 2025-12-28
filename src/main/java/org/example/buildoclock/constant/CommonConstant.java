package org.example.buildoclock.constant;

import java.util.HashMap;
import java.util.Map;

public class CommonConstant {
    public static final int CANVAS_WIDTH = 100;
    public static final int CANVAS_HEIGHT = 150;
    public static final int SCENE_WIDTH = 550;
    public static final int SCENE_HEIGHT = 350;
    public static final int IMG_WIDTH = 100;
    public static final int IMG_HEIGHT = 150;
    public static String prefixUrl = "src/main/resources/org/example/buildoclock/img/clock/";
    public static String emptyPng = "src/main/resources/org/example/buildoclock/img/clock/empty.png";
    public static String dividePng = "src/main/resources/org/example/buildoclock/img/clock/divide.png";

    public static Map<Integer, String> imgMap = new HashMap<Integer, String>(Map.of(
            0, prefixUrl + "0.png",
            1, prefixUrl + "1.png",
            2, prefixUrl + "2.png",
            3, prefixUrl + "3.png",
            4, prefixUrl + "4.png",
            5, prefixUrl + "5.png",
            6, prefixUrl + "6.png",
            7, prefixUrl + "7.png",
            8, prefixUrl + "8.png",
            9, prefixUrl + "9.png"
    ));
}
