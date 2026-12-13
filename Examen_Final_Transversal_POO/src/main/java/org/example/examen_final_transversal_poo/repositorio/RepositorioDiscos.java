package org.example.examen_final_transversal_poo.repositorio;

import org.example.examen_final_transversal_poo.dao.DiscoDao;
import org.example.examen_final_transversal_poo.dao.DiscoDaoSQL;
import org.example.examen_final_transversal_poo.model.Disco;

import java.util.ArrayList;
import java.util.List;

public class RepositorioDiscos {

    private final List<Disco> discos = new ArrayList<>();
    private final DiscoDao dao = new DiscoDaoSQL();


    public void cargar(){
        discos.clear();
        discos.addAll(dao.obtenerTodos());
    }

    public List<Disco> listarDiscos(){
        return new ArrayList<>(discos);
    }

    public void guardar(Disco disco){
        dao.insertar(disco);
        cargar();
    }

    public void actualizar(Disco disco){
        dao.actualizar(disco);
        cargar();
    }

    public void eliminar(String codigo){
        dao.eliminar(codigo);
        cargar();
    }

}
