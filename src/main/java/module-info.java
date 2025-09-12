module com.example.fx2month2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.fx2month2 to javafx.fxml;
    exports com.example.fx2month2;
}