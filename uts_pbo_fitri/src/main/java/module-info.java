module com.example.uts_pbo_fitri {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.uts_pbo_fitri to javafx.fxml;
    exports com.example.uts_pbo_fitri;
}