module org.example.examen_final_transversal_poo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens org.example.examen_final_transversal_poo to javafx.fxml;
    exports org.example.examen_final_transversal_poo;
}