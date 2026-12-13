package org.example.examen_final_transversal_poo.model;

public class Vinilo extends Disco implements DisponibleReserva {

    private int tamanioPulgadas;
    private int velocidadRpm;
    private int gramaje;


    public Vinilo(int gramaje, int tamanioPulgadas, int velocidadRpm) {
        setGramaje(gramaje);
        setTamanioPulgadas(tamanioPulgadas);
        setVelocidadRpm(velocidadRpm);
    }

    public Vinilo(String codigo, String titulo, String autor, int anio_lanzamiento, int precio_base, int gramaje, int tamanioPulgadas, int velocidadRpm) {
        super(codigo, titulo, autor, anio_lanzamiento, precio_base);
        setGramaje(gramaje);
        setTamanioPulgadas(tamanioPulgadas);
        setVelocidadRpm(velocidadRpm);
    }

    public Vinilo() {
    }

    public int getGramaje() {
        return gramaje;
    }

    public void setGramaje(int gramaje) {
        if (gramaje <120 || gramaje >220){
            throw new IllegalArgumentException("El gramaje debe estar entre 120 y 220");
        }
        this.gramaje = gramaje;
    }

    public int getTamanioPulgadas() {
        return tamanioPulgadas;
    }

    public void setTamanioPulgadas(int tamanioPulgadas) {
        if (tamanioPulgadas != 7 && tamanioPulgadas != 10 && tamanioPulgadas != 12) {
            throw  new IllegalArgumentException("El tamaño debe ser 7, 10 o 12 pulgadas");
        }
        this.tamanioPulgadas = tamanioPulgadas;
    }

    public int getVelocidadRpm() {
        return velocidadRpm;
    }

    public void setVelocidadRpm(int velocidadRpm) {
        if(velocidadRpm != 33 && velocidadRpm != 45 &&  velocidadRpm != 78) {
            throw new IllegalArgumentException("La velocidad de reproducción debe ser 33, 45 o 78 RPM.");
        }
        this.velocidadRpm = velocidadRpm;
    }

    @Override
    public String toString() {
        return "Vinilo{" +
                "gramaje=" + gramaje +
                ", tamanioPulgadas=" + tamanioPulgadas +
                ", velocidadRpm=" + velocidadRpm +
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
        if (tamanioPulgadas == 12) {
            recargo = 5000;
        } else if (tamanioPulgadas == 10) {
            recargo = 2500;
        }
        return (getPrecio_base() + recargo);
    }

    @Override
    public boolean estaDisponibleReserva() {

        if(getEstado().equals("En vitrina") && getGramaje()<180) {
            return true;
        }
        return false;
    }
}
