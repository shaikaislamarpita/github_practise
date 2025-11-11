module com.group17.oop_project_demoworkshop {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.group17.oop_project_demoworkshop to javafx.fxml;
    exports com.group17.oop_project_demoworkshop;
}