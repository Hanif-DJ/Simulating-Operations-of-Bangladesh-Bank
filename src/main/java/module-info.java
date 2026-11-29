module com.example.simulatingoperationsofbangladeshbank {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.simulatingoperationsofbangladeshbank to javafx.fxml;
    opens com.example.simulatingoperationsofbangladeshbank.arnob to javafx.fxml;
    exports com.example.simulatingoperationsofbangladeshbank;
    exports com.example.simulatingoperationsofbangladeshbank.abuhanif;
    opens com.example.simulatingoperationsofbangladeshbank.abuhanif to javafx.fxml;
}