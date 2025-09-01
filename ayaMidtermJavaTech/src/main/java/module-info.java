module org.example.ayajavatec {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires okhttp3;
    requires org.json;


    opens org.example.ayajavatec to javafx.fxml;
    exports org.example.ayajavatec;
    exports org.example.ayajavatec.Objects;


    opens org.example.ayajavatec.Objects to javafx.fxml;

}