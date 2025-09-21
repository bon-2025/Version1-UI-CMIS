module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens com.capstone.cmis to javafx.fxml;
    opens com.capstone.cmis.Shared to javafx.fxml;

    exports com.capstone.cmis;
//    exports com.example.demo.Shared;
    exports com.capstone.cmis.Shared;
}