package org.example.examen_final_transversal_poo.model;

import java.util.Arrays;
import java.util.List;

public class CD extends Disco implements DisponibleReserva{

    private int cantidadDisco;
    private String TipoEstuche;


    public CD() {
    }

    public CD(int cantidadDisco, String tipoEstuche) {
        setCantidadDisco(cantidadDisco);
        setTipoEstuche(tipoEstuche);
    }

    public CD(String codigo, String titulo, String autor, int anio_lanzamiento, int precio_base, int cantidadDisco, String tipoEstuche) {
        super(codigo, titulo, autor, anio_lanzamiento, precio_base);
        setCantidadDisco(cantidadDisco);
        setTipoEstuche(tipoEstuche);
    }

    public int getCantidadDisco() {
        return cantidadDisco;
    }

    public void setCantidadDisco(int cantidadDisco) {
        if (cantidadDisco < 1 || cantidadDisco > 10) {
            throw new IllegalArgumentException("Formato de codigo invalido. tiene que ser 1 a 10");
        }
        this.cantidadDisco = cantidadDisco;
    }


    public String getTipoEstuche() {
        return TipoEstuche;
    }

    public void setTipoEstuche(String tipoEstuche) {
        if (tipoEstuche == null || tipoEstuche.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de estuche no puede estar vacio");
        }
        List<String> opcionesValidas  = Arrays.asList("Jewel Case, Digipak,Boxset");
        if (!opcionesValidas.contains(tipoEstuche)) {
            throw new IllegalArgumentException("El tipo de estuche debe ser Jewel Case, Digipak o Boxset");
        }

        TipoEstuche = tipoEstuche;
    }


    @Override
    public String toString() {
        return "CD{" +
                "cantidadDisco=" + cantidadDisco +
                ", TipoEstuche='" + TipoEstuche + '\'' +
                ", anio_lanzamiento=" + anio_lanzamiento +
                ", autor='" + autor + '\'' +
                ", codigo='" + codigo + '\'' +
                ", estado='" + estado + '\'' +
                ", precio_base=" + precio_base +
                ", titulo='" + titulo + '\'' +
                '}';
    }

    @Override
    public int conseguirValorCalculado() {
        int recargo = 0;
        if (cantidadDisco > 1) {
            recargo = (cantidadDisco - 1) * 2000;
        }
        return (getPrecio_base() + recargo);
    }

    @Override
    public boolean estaDisponibleReserva() {
        return getEstado().equals("En vitrina");
    }
}
