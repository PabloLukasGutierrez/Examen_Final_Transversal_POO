package org.example.examen_final_transversal_poo.model;

public class CD extends Disco implements DisponibleReserva{

    private int cantidadDisco;
    private String TipoEstuche;


    public CD() {
    }


    public CD(int cantidadDisco, String tipoEstuche) {
        this.cantidadDisco = cantidadDisco;
        TipoEstuche = tipoEstuche;
    }

    public CD(String codigo, String titulo, String autor, int anio_lanzamiento, int precio_base, int cantidadDisco, String tipoEstuche) {
        super(codigo, titulo, autor, anio_lanzamiento, precio_base);
        this.cantidadDisco = cantidadDisco;
        TipoEstuche = tipoEstuche;
    }

    public int getCantidadDisco() {
        return cantidadDisco;
    }

    public void setCantidadDisco(int cantidadDisco) {
        this.cantidadDisco = cantidadDisco;
    }

    public String getTipoEstuche() {
        return TipoEstuche;
    }

    public void setTipoEstuche(String tipoEstuche) {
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
            recargo = (cantidadDisco - 1) *2000;
        }
    }

    @Override
    public boolean estaDisponibleReserva() {
        return false;
    }
}
