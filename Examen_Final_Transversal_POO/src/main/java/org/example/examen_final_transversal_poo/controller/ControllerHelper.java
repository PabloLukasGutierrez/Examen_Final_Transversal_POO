package org.example.examen_final_transversal_poo.controller;

import javafx.scene.control.Alert;

public class ControllerHelper {
    public static void mostrarError(String mensaje){
        Alert error = new Alert(Alert.AlertType.ERROR);
        error.setTitle("Error");
        error.setHeaderText("Ha ocurrido una Excepción!");
        error.setContentText(mensaje);
        error.show();
    }

    public static void mostrarInfo(String mensaje){
        Alert info = new Alert(Alert.AlertType.INFORMATION);
        info.setTitle("Info");
        info.setHeaderText("Información importante");
        info.setContentText(mensaje);
        info.show();
    }
}
