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

        cmbEstado.getItems().setAll(Estado_Revision,Estado_Vitrina, Estado_Reservado, Estado_Vendido);
        cmbEstado.setValue(Estado_Revision);
        cmbEstado.setDisable(true);


        cmbTipoEstuche.getItems().setAll("Seleccione",Tipo_JewelCase, Tipo_Digipak, Tipo_Boxset);
        cmbTipoEstuche.getSelectionModel().select(0);

        configurarTabla();

        tblDiscos.setItems(discos);

        recargarTabla();

        cmbProveedor.setPromptText("Seleccione un proveedor");
        cmbProveedor.getItems().clear();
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
        txtCodigo.setDisable(true);
        txtCodigo.setText(seleccionado.getCodigo());
        txtAutor.setText(seleccionado.getAutor());
        txtTitulo.setText(seleccionado.getTitulo());
        txtAnio.setText(String.valueOf(seleccionado.getAnio_lanzamiento()));
        txtPrecioBase.setText(String.valueOf(seleccionado.getPrecio_base()));
        cmbEstado.setDisable(false);
        cmbEstado.setValue(seleccionado.getEstado());
        cmbProveedor.setValue(repoProveedores.listarProveedor(seleccionado.getId_proveedor()));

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

        cambiarTipo();
        cmbTipo.setDisable(true);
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
        mostrarInfo("Se ha eliminado el disco");
    }

    @FXML
    private void registrar() {
        Disco disco;
        try {
            disco = crearDiscoDesdeFormulario();
            if(discoEnEdicion == null){
                validarInventario(disco);
                proveedorValidarCantidad(disco.getId_proveedor());
            }else if (discoEnEdicion.getId_proveedor() != disco.getId_proveedor()) {
                proveedorValidarCantidad(disco.getId_proveedor());
            }

            if (discoEnEdicion != null) {
                String estadoNuevo = cmbEstado.getValue();
                String estadoAnterior = discoEnEdicion.getEstado();

                if (Estado_Reservado.equals(estadoNuevo)) {

                    if (!Estado_Vitrina.equals(estadoAnterior) && !Estado_Reservado.equals(estadoAnterior)) {
                        throw new IllegalArgumentException("Solo los discos que están 'En vitrina' pueden ser reservados.");
                    }
                    disco.setEstado(estadoAnterior);
                    validarDisponibleReserva(disco);
                }
                disco.setEstado(estadoNuevo);
            }
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }
        try {

            if (discoEnEdicion == null) {
                repo.guardar(disco);
                mostrarInfo(disco.getCodigo() +" "+ disco.getTitulo() + " registrado correctamente.");
            } else {
                repo.actualizar(disco);
                mostrarInfo(disco.getCodigo() + " " + disco.getTitulo() + " actualizado correctamente.");
            }
        } catch (PersistenciaException e) {
            mostrarError("Error al guardar la información: " + e.getMessage());
            return;
        }
        cmbEstado.setValue(Estado_Revision);
        cmbEstado.setDisable(true);
        recargarTabla();
        limpiarFormulario();
    }


    private Disco crearDiscoDesdeFormulario() {
        String tipo = cmbTipo.getValue();
        String proveedor = cmbProveedor.getValue();
        if (tipo == null || "Seleccione".equals(tipo)) {
            throw new IllegalArgumentException("Tipo: debe seleccionar CDS o Vinilo en los tipos!");
        }
        if (proveedor == null) {
            throw new IllegalArgumentException("Proveedor: debe estar seleccionado!");
        }

        int id_proveedor = repoProveedores.buscarProveedor(proveedor);
        String codigo = txtCodigo.getText();
        String titulo = txtTitulo.getText();
        String autor = txtAutor.getText();
        int anio_lanzamento = leerAnioLanzamiento();
        int precio_base = leerPrecioBase();

        if (Tipo_CD.equals(tipo)) {
            int cantidadDiscos = leerCantidadDiscos();
            String tipoEstuche = cmbTipoEstuche.getValue();
            if (tipoEstuche == null || "Seleccione".equals(tipoEstuche)) {
                throw new IllegalArgumentException("Debe seleccionar el tipo de estuche del CD");
            }
            CD cd = new CD(codigo,titulo,autor,anio_lanzamento,precio_base,cantidadDiscos,tipoEstuche);
            cd.setId_proveedor(id_proveedor);
            return cd;
        }
        Vinilo vinilo = new Vinilo(codigo,titulo,autor,anio_lanzamento,precio_base,leerGramaje(),leerTamanio(),leerVelocidad());
        vinilo.setId_proveedor(id_proveedor);
        return vinilo;
    }


    private int leerAnioLanzamiento() {
        int anioLanzamiento;
        try {
            anioLanzamiento = Integer.parseInt(txtAnio.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Año de fabricación: debe ser un número entero entre 1950 y 2026.");
        }
        return anioLanzamiento;
    }

    private int leerPrecioBase() {
        int precioBase;
        try {
            precioBase = Integer.parseInt(txtPrecioBase.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("l precio base debe ser un número entero entre 1000 y 100000 pesos!");
        }
        return precioBase;
    }

    private int leerCantidadDiscos() {
        int cantidadDiscos;
        try {
            cantidadDiscos = Integer.parseInt(txtCantidadDiscos.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Formato de codigo invalido. tiene que ser 1 a 10  y un número entero!");
        }
        return cantidadDiscos;
    }

    private int leerTamanio() {
        int tamanio;
        try {
            tamanio = Integer.parseInt(txtTamanio.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El tamaño debe ser 7, 10 o 12 pulgadas y debe ser un número entero");
        }
        return tamanio;
    }

    private int leerVelocidad() {
        int velocidad;
        try {
            velocidad = Integer.parseInt(txtVelocidad.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("La velocidad de reproducción debe ser 33, 45 o 78 RPM y ser un número entero");
        }
        return velocidad;
    }

    private int leerGramaje() {
        int gramaje;
        try {
            gramaje = Integer.parseInt(txtGramaje.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El gramaje debe estar entre 120 y 220 y tiene que ser un número entero");
        }
        return gramaje;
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
            String nombreProveedor = repoProveedores.listarProveedor(i.getId_proveedor());

            if (nombreProveedor != null && !proveedores.contains(nombreProveedor)) {
                proveedores.add(nombreProveedor);
            }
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

    private void validarInventario(Disco nuevoDisco) {
        int contadorCDS = 0;
        int contadorVinilos = 0;
        for (Disco i : discos) {
            if (i instanceof CD && !Estado_Vendido.equals(i.getEstado())) {
                contadorCDS++;
            } else if (i instanceof Vinilo && !Estado_Vendido.equals(i.getEstado())) {
                contadorVinilos++;
            }
        }
        if (nuevoDisco instanceof CD && contadorCDS >= 8) {
            throw new IllegalArgumentException("No puede haber más de 8 CDs en el inventario.");
        }
        if (nuevoDisco instanceof Vinilo && contadorVinilos >= 6) {
            throw new IllegalArgumentException("No puede haber más de 6 Vinilos en el inventario.");
        }
    }


    private void proveedorValidarCantidad(int id_proveedor) {
        if(repoProveedores.cantidadDeProductos(id_proveedor) >=4){
            throw new IllegalArgumentException("Un proveedor no puede tener más de 4 productos");
        }
    }

    private void validarDisponibleReserva(Disco disco) {
        if (disco instanceof CD cd && !cd.estaDisponibleReserva()) {
            throw new IllegalArgumentException("El CD debe estar 'En vitrina' para ser reservado.");
        }
        if (disco instanceof Vinilo vinilo && !vinilo.estaDisponibleReserva()) {
            throw new IllegalArgumentException("El Vinilo debe estar 'En vitrina' y tener un gramaje menor a 180g para ser reservado.");
        }
    }


    private void limpiarFormulario(){
        discoEnEdicion = null;
        cmbTipo.setDisable(false);
        cmbTipo.getSelectionModel().select(0);
        btnRegistrar.setText("Registrar");
        txtCodigo.clear();
        txtAutor.clear();
        txtTitulo.clear();
        txtAnio.clear();
        txtPrecioBase.clear();
        cmbEstado.getSelectionModel().select(0);
        txtCantidadDiscos.clear();
        cmbTipoEstuche.getSelectionModel().select(0);
        txtTamanio.clear();
        txtVelocidad.clear();
        txtGramaje.clear();
        txtCodigo.setDisable(false);
        cmbProveedor.getSelectionModel().clearSelection();
        cmbEstado.setValue(Estado_Revision);
        cmbEstado.setDisable(true);

    }






}
