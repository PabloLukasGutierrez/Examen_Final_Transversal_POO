package org.example.examen_final_transversal_poo.dao;

import org.example.examen_final_transversal_poo.model.Disco;

import java.util.List;

public interface DiscoDao {

    List<Disco> obtenerTodos();

    void insertar (Disco disco);

    void actualizar (Disco disco);

    void eliminar (String codigo);

}
