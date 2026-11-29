module com.example.simulatingoperationsofbangladeshbank {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens com.example.simulatingoperationsofbangladeshbank to javafx.fxml, javafx.base;
    opens com.example.simulatingoperationsofbangladeshbank.abuhanif to javafx.fxml, javafx.base;
    opens com.example.simulatingoperationsofbangladeshbank.ZahidulHaque to javafx.fxml, javafx.base;
    opens com.example.simulatingoperationsofbangladeshbank.towfiqur to javafx.fxml, javafx.base;
    opens com.example.simulatingoperationsofbangladeshbank.arnob to javafx.fxml, javafx.base;

    exports com.example.simulatingoperationsofbangladeshbank;
    exports com.example.simulatingoperationsofbangladeshbank.abuhanif;
    exports com.example.simulatingoperationsofbangladeshbank.ZahidulHaque;
    exports com.example.simulatingoperationsofbangladeshbank.towfiqur;
    exports com.example.simulatingoperationsofbangladeshbank.arnob;
}