module com.schooltracker.practica4 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.schooltracker.practica4 to javafx.fxml;
    exports com.schooltracker.practica4;
}