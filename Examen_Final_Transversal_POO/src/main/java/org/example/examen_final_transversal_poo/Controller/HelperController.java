package org.example.examen_final_transversal_poo.controller;

import javafx.scene.control.Alert;

public class HelperController {


    public static void mostrarError(String msg){
        Alert error = new Alert(Alert.AlertType.ERROR);
        error.setTitle("Error");
        error.setHeaderText(null);
        error.setContentText(msg);
        error.show();


    }

    public static void mostrarInformacion(String msg){
        Alert error = new Alert(Alert.AlertType.INFORMATION);
        error.setTitle("Informacion");
        error.setHeaderText(null);
        error.setContentText(msg);
        error.show();


    }



}
