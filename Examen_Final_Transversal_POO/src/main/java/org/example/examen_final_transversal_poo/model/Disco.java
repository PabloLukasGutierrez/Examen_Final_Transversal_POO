package org.example.examen_final_transversal_poo.model;

public abstract class Disco {

    protected int id_proveedor;
    protected String codigo;
    protected String titulo;
    protected String autor;
    protected int anio_lanzamiento;
    protected int precio_base;
    protected String estado;

    public Disco() {
    }

    public Disco(String codigo, String titulo, String autor, int anio_lanzamiento, int precio_base) {
        setCodigo(codigo);
        setTitulo(titulo);
        setAutor(autor);
        setAnio_lanzamiento(anio_lanzamiento);
        setPrecio_base(precio_base);
        setEstado("En revisión");
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo.isBlank() || !codigo.matches("^(DSC|VIN)-\\d{4}$")){
            throw new IllegalArgumentException("Formato de codigo invalido. tiene que ser DSC-xxxx o VIN-xxxx");
        }
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if(titulo.isBlank()){
            throw new IllegalArgumentException("El titulo no puede estar vacio");
        }
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if(autor.isBlank()){
            throw new IllegalArgumentException("El autor no puede estar vacio!");
        }
        this.autor = autor;
    }

    public int getAnio_lanzamiento() {
        return anio_lanzamiento;
    }

    public void setAnio_lanzamiento(int anio_lanzamiento) {
        if (anio_lanzamiento<1950 || anio_lanzamiento>2026) {
            throw new IllegalArgumentException("El año de lanzamiento tiene que estar entre 1950 y este año!");
        }
        this.anio_lanzamiento = anio_lanzamiento;
    }

    public int getPrecio_base() {
        return precio_base;
    }

    public void setPrecio_base(int precio_base) {
        if (precio_base < 1000 || precio_base > 100000) {
            throw new IllegalArgumentException("El precio base debe ser entre 1000 y 100000 pesos!");
        }
        this.precio_base = precio_base;
    }

    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        if(estado.isBlank() || (!estado.equals("En revisión") && !estado.equals("En vitrina") && !estado.equals("Reservado") && !estado.equals("Vendido"))) {
            throw new IllegalArgumentException("Valor ingresado en el estado es incorrecto!");
        }
        this.estado = estado;
    }

    public int getId_proveedor() {
        return id_proveedor;
    }

    public void setId_proveedor(int id_proveedor) {
        this.id_proveedor = id_proveedor;
    }

    @Override
    public String toString() {
        return "Disco{" +
                "codigo='" + codigo + '\'' +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anio_lanzamiento=" + anio_lanzamiento +
                ", precio_base=" + precio_base +
                '}';
    }

    public abstract int conseguirValorCalculado();
}
