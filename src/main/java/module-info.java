module com.example.onlinevotingsystem {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;
    requires jbcrypt;

    opens com.example.onlinevotingsystem to javafx.fxml;
    exports com.example.onlinevotingsystem;
}