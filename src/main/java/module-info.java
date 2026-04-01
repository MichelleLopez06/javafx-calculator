module org.example.michellelopez4 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.michellelopez4 to javafx.fxml;
    exports org.example.michellelopez4;
}