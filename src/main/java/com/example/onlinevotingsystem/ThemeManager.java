package com.example.onlinevotingsystem;

import javafx.scene.Scene;

public class ThemeManager {

    public static void apply(Scene scene) {

        scene.getStylesheets().clear();

        scene.getStylesheets().add(

                ThemeManager.class
                        .getResource("style.css")
                        .toExternalForm()

        );

    }

}