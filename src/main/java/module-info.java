module org.example.grafika {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.grafika to javafx.fxml;
    exports org.example.grafika;
}