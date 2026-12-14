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
import org.example.examen_final_transversal_poo.repositorio.RepositorioProveedores;

import java.util.ArrayList;
import java.util.List;

import static org.example.examen_final_transversal_poo.controller.ControllerHelper.mostrarError;
import static org.example.examen_final_transversal_poo.controller.ControllerHelper.mostrarInfo;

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
    private final RepositorioProveedores repoProveedores = new RepositorioProveedores();


    private final ObservableList<Disco> discos = FXCollections.observableArrayList();
    private final ObservableList<String> proveedores = FXCollections.observableArrayList();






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
        cambiarTipo();
        cmbTipo.setOnAction(e -> cambiarTipo());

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

        cmbTipo.setPromptText("Seleccione un proveedor");
        cmbProveedor.getItems().setAll(listaProveedores());
        tblDiscos.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            mostrarProveedor();
        });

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
        Disco seleccionado = tblDiscos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Debe seleccionar un disco de la tabla para editarlo.");
            return;
        }
        discoEnEdicion = seleccionado;
        txtCodigo.setText(seleccionado.getCodigo());
        txtAutor.setText(seleccionado.getAutor());
        txtTitulo.setText(seleccionado.getTitulo());
        txtAnio.setText(String.valueOf(seleccionado.getAnio_lanzamiento()));
        txtPrecioBase.setText(String.valueOf(seleccionado.getPrecio_base()));
        cmbEstado.setValue(seleccionado.getEstado());

        if (seleccionado instanceof CD cd) {
            cmbTipo.setValue(Tipo_CD);
            txtCantidadDiscos.setText(String.valueOf(cd.getCantidadDisco()));
            cmbTipoEstuche.setValue(cd.getTipoEstuche());

        }else if  (seleccionado instanceof Vinilo vinilo) {
            cmbTipo.setValue(TIPO_vinilo);
            txtTamanio.setText(String.valueOf(vinilo.getTamanioPulgadas()));
            txtVelocidad.setText(String.valueOf(vinilo.getVelocidadRpm()));
            txtGramaje.setText(String.valueOf(vinilo.getGramaje()));
        }

        cmbTipo.setDisable(true);
        btnEditar.setDisable(true);
        btnRegistrar.setText("Guardar");

    }

    @FXML
    private void eliminar(){
        Disco seleccionado = tblDiscos.getSelectionModel().getSelectedItem();
        if(seleccionado == null){
            mostrarError("Debe seleccionar un disco en la tabla para eliminar");
            return;
        }
        try{
            repo.eliminar(seleccionado.getCodigo());

        }catch (PersistenciaException e){
            mostrarError("Error al eliminar el disco");
            return;
        }
        if (seleccionado == discoEnEdicion){
            limpiarFormulario();
        }
        recargarTabla();
        btnEliminar.setDisable(true);
        mostrarInfo("Se ha eliminado el disco");
    }

    @FXML
    private void registrar() {

        String tipo = cmbTipo.getValue();
        if (tipo == null || "Seleccione".equals(tipo)) {
            mostrarError("Debe seleccionar un tipo de disco (Cd o Vinilo)");
            return;
        }
        String codigo = txtCodigo.getText().trim();
        if (codigo.isEmpty()) {
            mostrarError("Debe ingresar un codigo");
            return;
        }

        if (discoEnEdicion == null) {
            boolean codigoExiste = discos.stream().anyMatch(d -> d.getCodigo().equalsIgnoreCase(codigo));
            if (codigoExiste) {
                mostrarError("Ya existe un disco registrado con el mismo codigo ");
                return;
            }
        }

        String titulo = txtTitulo.getText().trim();
        if (titulo.isEmpty()) {
            mostrarError("Debe ingresar el titulo del album");
            return;
        }

        String autor = txtAutor.getText().trim();
        if (autor.isEmpty() || autor.isBlank()) {
            mostrarError("Debe ingresar el autor");
            return;
        }

        int anio;
        try {
            anio = Integer.parseInt(txtAnio.getText().trim());
            if (anio < 1950 || anio > 2026) {
                mostrarError("El año de lanzamiento debe estar entre 1950 y 2026");
                return;
            }
        } catch (Exception e) {
            mostrarError("El año de lanzamiento debe ser un numero entero");
            return;
        }
        int precioBase;
        try {
            precioBase = Integer.parseInt(txtPrecioBase.getText().trim());
            if (precioBase < 1000 || precioBase > 100000) {
                mostrarError("El precio base debe estar entre 1.000 y 100.000");
                return;
            }
        } catch (Exception e) {
            mostrarError("El precio base debe ser un numero entero");
            return;
        }

        String estado = cmbEstado.getValue();
        if (estado == null || estado.equals("Seleccione")) {
            mostrarError("Debe seleccionar un estado.");
            return;
        }

        Disco disco;
        if (tipo.equals(Tipo_CD)) {
            int cantidadDiscos;
            try {
                cantidadDiscos = Integer.parseInt(txtCantidadDiscos.getText().trim());
                if (cantidadDiscos < 1 || cantidadDiscos > 10) {
                    mostrarError("La cantidad de discos debe ser entre 1 y 10");
                    return;
                }
            } catch (NumberFormatException e) {
                mostrarError("La cantidad de discos debe ser un numero entero");
                return;
            }
            String tipoEstuche = cmbTipoEstuche.getValue();
            if (tipoEstuche == null || tipoEstuche.equals("Seleccione")) {
                mostrarError("Debe seleccionar un tipo de estuche (Jewel Case, Digipak o Boxset)");
                return;
            }
            disco = new CD(codigo, titulo, autor, anio, precioBase, cantidadDiscos, tipoEstuche);
            disco.setEstado(estado);

        }else {
            int tamanioPulgadas;
            try {
                tamanioPulgadas = Integer.parseInt(txtTamanio.getText().trim());
                if (tamanioPulgadas != 7 && tamanioPulgadas != 10 && tamanioPulgadas != 12) {
                    mostrarError("El tamaño debe ser 7, 10 o 12 pulgadas");
                    return;
                }
            } catch (Exception e) {
                mostrarError("El tamaño debe ser un numero entero");
                return;
            }
            int velocidad;
            try {
                velocidad = Integer.parseInt(txtVelocidad.getText().trim());
                if (velocidad != 33 && velocidad != 45 && velocidad != 78) {
                    mostrarError("La velocidad debe ser 33, 45 o 78 RPM");
                    return;
                }
            } catch (Exception e) {
                mostrarError("La velocidad debe ser un numero entero");
                return;
            }

            int gramaje;
            try {
                gramaje = Integer.parseInt(txtGramaje.getText().trim());
                if (gramaje < 120 || gramaje > 220) {
                    mostrarError("El gramaje debe estar entre 120 y 220 gramos");
                    return;
                }
            } catch (Exception e) {
                mostrarError("El gramaje debe ser un numero entero");
                return;
            }
            disco = new Vinilo(codigo, titulo, autor, anio, precioBase, gramaje,tamanioPulgadas,velocidad);
            disco.setEstado(estado);
        }
        try {
            if (discoEnEdicion == null) {
                repo.guardar(disco);
                mostrarInfo("Se ha registrado el disco correctamente");
            } else {
                repo.actualizar(disco);
                mostrarInfo("Se ha actualizado el disco correctamente");
            }
            limpiarFormulario();
            recargarTabla();
        } catch (PersistenciaException e) {
            e.printStackTrace();
            mostrarError("Error de BD: " + e.getMessage());
        }
    }

    @FXML
    private void cambiarTipo() {
        String tipo = cmbTipo.getValue();
        boolean esCd = Tipo_CD.equals(tipo);
        boolean esVinilo = TIPO_vinilo.equals(tipo);

        txtCantidadDiscos.setDisable(!esCd);
        cmbTipoEstuche.setDisable(!esCd);

        txtTamanio.setDisable(!esVinilo);
        txtVelocidad.setDisable(!esVinilo);
        txtGramaje.setDisable(!esVinilo);
    }



    private List<String> listaProveedores(){
        proveedores.clear();
        for(Disco i : discos ){
            proveedores.add(repoProveedores.listarProveedor(i.getId_proveedor()));
        }
        return proveedores;
    }

    private void mostrarProveedor(){
        Disco discoSeleccionado = tblDiscos.getSelectionModel().getSelectedItem();
        if(discoSeleccionado == null){
            lblProveedor.setText(" ");
        }else{
            lblProveedor.setText(repoProveedores.listarProveedor(discoSeleccionado.getId_proveedor()));
        }
    }



    private void limpiarFormulario(){
        discoEnEdicion = null;
        cmbTipo.setDisable(false);
        cmbTipo.getSelectionModel().select(0);
        btnRegistrar.setText("Registrar");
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
