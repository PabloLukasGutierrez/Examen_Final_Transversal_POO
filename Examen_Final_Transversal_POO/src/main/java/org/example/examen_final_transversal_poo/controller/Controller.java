package org.example.examen_final_transversal_poo.controller;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.examen_final_transversal_poo.dao.PersistenciaException;
import org.example.examen_final_transversal_poo.model.CD;
import org.example.examen_final_transversal_poo.model.Disco;
import org.example.examen_final_transversal_poo.model.Vinilo;
import org.example.examen_final_transversal_poo.repositorio.RepositorioDiscos;

public class Controller {


    private static final String Tipo_CD = "Cd";
    private static final String TIPO_vinilo = "Vinilo";


    private static final String Estado_Revision = "En revisión";
    private static final String Estado_Vitrina = "En vitrina";
    private static final String Estado_Reservado = "Reservado";
    private static final String Estado_Vendido = "Vendido";



    private static final String Tipo_JewelCase = "Jewel Case";
    private static final String Tipo_Digipak = "Digipak";
    private static final String Tipo_Boxset =  "Boxset";

    private final RepositorioDiscos repo = new RepositorioDiscos();


    private final ObservableList<Disco> discos = FXCollections.observableArrayList();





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
    private ComboBox<String> cmbProveedor;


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
    private TextField txtTitulo;

    @FXML
    private Label lblProveedor;


    @FXML
    private Button btnRegistrar;
    @FXML
    private Button btnEditar;
    @FXML
    private Button btnEliminar;


    @FXML
    private TableView<Disco> tblDiscos;
    @FXML
    private TableColumn<Disco, String> colCodigo;
    @FXML
    private TableColumn<Disco, String> colTitulo;
    @FXML
    private TableColumn<Disco, String> colAutor;
    @FXML
    private TableColumn<Disco, Integer> colAnioLanzamiento;
    @FXML
    private TableColumn<Disco, Integer> colPrecioCalculado;
    @FXML
    private TableColumn<Disco, String> colEstado;
    @FXML
    private TableColumn<Disco, Integer> colCantidadDiscos;
    @FXML
    private TableColumn<Disco, String> colTipoEstuche;
    @FXML
    private TableColumn<Disco, Integer> colTamanio;
    @FXML
    private TableColumn<Disco, Integer> colVelocidad;
    @FXML
    private TableColumn<Disco, Integer> colGramaje;


    private Disco discoEnEdicion;


    @FXML
    public void initialize() {

        cmbTipo.getItems().setAll("Seleccione",Tipo_CD, TIPO_vinilo);
        cmbTipo.getSelectionModel().select(0);

        cmbEstado.getItems().setAll("Seleccione",Estado_Revision, Estado_Vitrina, Estado_Reservado, Estado_Vendido);
        cmbEstado.getSelectionModel().select(0);

        cmbTipoEstuche.getItems().setAll("Seleccione",Tipo_JewelCase, Tipo_Digipak, Tipo_Boxset);
        cmbTipoEstuche.getSelectionModel().select(0);
        configurarTabla();

        tblDiscos.setItems(discos);

        try{
            repo.cargar();
            discos.setAll(repo.listarDiscos());
        }catch (PersistenciaException e){
            System.out.println(e.getMessage());
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }




    }

    private void configurarTabla(){

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colAutor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAutor()));
        colAnioLanzamiento.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getAnio_lanzamiento()));
        colPrecioCalculado.setCellValueFactory(c-> new SimpleObjectProperty<>(c.getValue().conseguirValorCalculado()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colCantidadDiscos.setCellValueFactory(c-> {
            if(c.getValue() instanceof  CD cd){
                return new SimpleObjectProperty<>(cd.getCantidadDisco());
            }
            return new SimpleObjectProperty<>(null);
        });
        colTipoEstuche.setCellValueFactory(c -> {
            if (c.getValue() instanceof CD cd) {
                return new SimpleStringProperty(cd.getTipoEstuche());
            }
            return new SimpleStringProperty(" ");
        });
        colTamanio.setCellValueFactory(c -> {
            if (c.getValue() instanceof Vinilo vinilo) {
                return new SimpleObjectProperty<>(vinilo.getTamanioPulgadas());
            }

            return new SimpleObjectProperty<>(null);

        });
        colVelocidad.setCellValueFactory(c -> {
            if (c.getValue() instanceof Vinilo vinilo) {
                return new SimpleObjectProperty<>(vinilo.getVelocidadRpm());
            }
            return new SimpleObjectProperty<>(null);
        });
        colGramaje.setCellValueFactory(c -> {
            if (c.getValue() instanceof Vinilo vinilo) {
                return new SimpleObjectProperty<>(vinilo.getGramaje());
            }
            return new SimpleObjectProperty<>(null);
        });


    }

    private boolean recargarTabla() {
        try {
            repo.cargar();
            discos.setAll(repo.listarDiscos());
            return true;
        } catch (PersistenciaException e) {
            discos.clear();
            return false;
        }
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







    private void limpiarFormulario(){
        discoEnEdicion = null;
        cmbTipo.setDisable(false);
        cmbTipo.getSelectionModel().select(0);
        txtCodigo.clear();
        txtAutor.clear();
        txtAnio.clear();
        txtPrecioBase.clear();
        cmbEstado.getSelectionModel().select(0);
        txtCantidadDiscos.clear();
        cmbTipoEstuche.getSelectionModel().select(0);
        txtTamanio.clear();
        txtVelocidad.clear();
        txtGramaje.clear();

    }






}
