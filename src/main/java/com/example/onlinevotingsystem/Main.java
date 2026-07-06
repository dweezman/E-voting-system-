package com.example.onlinevotingsystem;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    public static Stage primaryStage;

    @Override
    public void start(Stage stage) {

        primaryStage = stage;
        //PasswordMigration.migratePasswords();
      LoginPage.show();
   //    RegistrationPage.show();
//        AdminLoginPage.show();

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}