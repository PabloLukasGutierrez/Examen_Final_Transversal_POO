package org.example.examen_final_transversal_poo.model;

public class Vinilo extends Disco implements DisponibleReserva {

    
    @Override
    public int conseguirValorCalculado() {
        return 0;
    }

    @Override
    public boolean estaDisponibleReserva() {
        return false;
    }
}
