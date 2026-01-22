module bd.edu.seu.doctors_point {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires de.jensd.fx.glyphs.fontawesome;


    opens bd.edu.seu.doctors_point to javafx.fxml;
    exports bd.edu.seu.doctors_point;
    exports bd.edu.seu.doctors_point.Controller;
    opens bd.edu.seu.doctors_point.Controller to javafx.fxml;
    exports bd.edu.seu.doctors_point.model;
    opens bd.edu.seu.doctors_point.model to javafx.fxml;
    exports bd.edu.seu.doctors_point.service;
    opens bd.edu.seu.doctors_point.service to javafx.fxml;
    exports bd.edu.seu.doctors_point.utility;
    opens bd.edu.seu.doctors_point.utility to javafx.fxml;
}