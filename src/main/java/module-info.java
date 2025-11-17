module com.mycompany.lab9 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.mycompany.lab9 to javafx.fxml;
    exports com.mycompany.lab9;
}
