package org.example.examen_final_transversal_poo.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.examen_final_transversal_poo.model.Disco;
import org.example.examen_final_transversal_poo.repositorio.Repositorio;

public class Controller {


    private static final String Tipo_CD = "Cd";
    private static final String TIPO_vinilo = "Vinilo";

    private final Repositorio repo = new Repositorio();
    private final ObservableList<Disco> disco = FXCollections.observableArrayList();

    HelperController helper = new HelperController();


    @FXML
    private ComboBox<String> cmbTipo;
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtAnio;
    @FXML
    private TextField txtAutor;
    @FXML
    private TextField txtPrecioBase;
    @FXML
    private ComboBox<String> cmbEstado;


    @FXML
    private TextField txtCantidadDiscos;
    @FXML
    private ComboBox<String> cmbTipoEstuche;


    @FXML
    private TextField txtTamanio;
    @FXML
    private TextField txtVelocidad;
    @FXML
    private TextField txtGramaje;


    @FXML
    private Button btnRegistrar;
    @FXML
    private Button btnEditar;
    @FXML
    private Button btnEliminar;


    @FXML
    private TableView<Disco> tblDiscos;
    @FXML
    private TableColumn<Object, String> colCodigo;
    @FXML
    private TableColumn<Object, String> colAutor;
    @FXML
    private TableColumn<Object, Integer> colAnio;
    @FXML
    private TableColumn<Object, Double> colPrecioBase;
    @FXML
    private TableColumn<Object, String> colEstado;
    @FXML
    private TableColumn<Object, Integer> colCantidadDiscos;
    @FXML
    private TableColumn<Object, String> colTipoEstuche;
    @FXML
    private TableColumn<Object, String> colTamanio;
    @FXML
    private TableColumn<Object, String> colVelocidad;
    @FXML
    private TableColumn<Object, Integer> colGramaje;

    @FXML
    public void initialize() {

        cmbTipo.getItems().setAll("Seleccione",Tipo_CD, TIPO_vinilo);
        cmbTipo.getSelectionModel().select(0);


        cmbTipo.getItems().addAll("CD", "Vinilo");
        cmbEstado.getItems().addAll("Nuevo", "Usado");
        cmbTipoEstuche.getItems().addAll("Jewel Case", "Digipak", "Slim");
    }

    @FXML
    private void editar(){

    }

    @FXML
    private void eliminar(){

    }

    @FXML
    private void registrar(){

    }




}
