package org.example.examen_final_transversal_poo.dao;

import org.example.examen_final_transversal_poo.conexionBD.ConexionBD;
import org.example.examen_final_transversal_poo.model.CD;
import org.example.examen_final_transversal_poo.model.Disco;
import org.example.examen_final_transversal_poo.model.Vinilo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DiscoDaoSQL  implements DiscoDao{
    @Override
    public List<Disco> obtenerTodos() {
        List<Disco> discos = new ArrayList<>();
        String sql = "SELECT * FROM DISCO";
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();){
            while(rs.next()) {
                if (rs.getString("CODIGO").startsWith("CDS-")) {
                    CD cd = new CD();
                    cd.setCodigo(rs.getString("CODIGO"));
                    cd.setTitulo(rs.getString("TITULO"));
                    cd.setAutor(rs.getString("AUTOR"));
                    cd.setAnio_lanzamiento(rs.getInt("ANIO_LANZAMIENTO"));
                    cd.setEstado(rs.getString("ESTADO"));
                    cd.setPrecio_base(rs.getInt("PRECIO_BASE"));
                    cd.setCantidadDisco(rs.getInt("CANTIDAD_DISCOS"));
                    cd.setTipoEstuche(rs.getString("TIPO_ESTUCHE"));
                    cd.setId_proveedor(rs.getInt("ID_PROVEEDOR"));
                    discos.add(cd);
                }else {
                    Vinilo vinilo = new Vinilo();
                    vinilo.setCodigo(rs.getString("CODIGO"));
                    vinilo.setTitulo(rs.getString("TITULO"));
                    vinilo.setAutor(rs.getString("AUTOR"));
                    vinilo.setAnio_lanzamiento(rs.getInt("ANIO_LANZAMIENTO"));
                    vinilo.setEstado(rs.getString("ESTADO"));
                    vinilo.setPrecio_base(rs.getInt("PRECIO_BASE"));
                    vinilo.setTamanioPulgadas(rs.getInt("TAMANIO_PULGADAS"));
                    vinilo.setGramaje(rs.getInt("GRAMAJE"));
                    vinilo.setVelocidadRpm(rs.getInt("VELOCIDADRPM"));
                    vinilo.setId_proveedor(rs.getInt("ID_PROVEEDOR"));
                    discos.add(vinilo);
                }
            }
            return discos;
        }catch (SQLException e){
            throw new PersistenciaException(e.getMessage(), e);
        }
    }


    @Override
    public void insertar(Disco disco) {

    }

    @Override
    public void actualizar(Disco disco) {

    }

    @Override
    public void eliminar(String codigo) {

    }
}
