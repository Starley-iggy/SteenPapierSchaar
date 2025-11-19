module com.example.steenpapierschaar {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.steenpapierschaar to javafx.fxml;
    exports com.example.steenpapierschaar;
}