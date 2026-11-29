module com.example.simulatingoperationsofbangladeshbank {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.simulatingoperationsofbangladeshbank to javafx.fxml;
    exports com.example.simulatingoperationsofbangladeshbank;

    opens com.example.simulatingoperationsofbangladeshbank.towfiqur to javafx.fxml, javafx.base;
    exports com.example.simulatingoperationsofbangladeshbank.towfiqur;
}