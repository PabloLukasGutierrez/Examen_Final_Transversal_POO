package org.example.examen_final_transversal_poo.dao;

import org.example.examen_final_transversal_poo.conexionBD.ConexionBD;
import org.example.examen_final_transversal_poo.model.CD;
import org.example.examen_final_transversal_poo.model.Disco;
import org.example.examen_final_transversal_poo.model.Vinilo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiscoDaoSQL  implements DiscoDao{
    @Override
    public List<Disco> obtenerTodos() {
        List<Disco> discos = new ArrayList<>();
        String sql = "SELECT * FROM DISCO";
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()) {
                if (rs.getString("CODIGO").startsWith("DSC-")) {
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
                }else if (rs.getString("CODIGO").startsWith("VIN-")) {
                    Vinilo vinilo = new Vinilo();
                    vinilo.setCodigo(rs.getString("CODIGO"));
                    vinilo.setTitulo(rs.getString("TITULO"));
                    vinilo.setAutor(rs.getString("AUTOR"));
                    vinilo.setAnio_lanzamiento(rs.getInt("ANIO_LANZAMIENTO"));
                    vinilo.setEstado(rs.getString("ESTADO"));
                    vinilo.setPrecio_base(rs.getInt("PRECIO_BASE"));
                    vinilo.setTamanioPulgadas(rs.getInt("TAMANIO_PULGADA"));
                    vinilo.setGramaje(rs.getInt("GRAMAJE"));
                    vinilo.setVelocidadRpm(rs.getInt("VELOCIDAD_REPRODUCCION"));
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

        String sql ="INSERT INTO DISCO(ID_PROVEEDOR,CODIGO,TITULO,AUTOR,ANIO_LANZAMIENTO,PRECIO_BASE,ESTADO,CANTIDAD_DISCOS,TIPO_ESTUCHE,TAMANIO_PULGADA,VELOCIDAD_REPRODUCCION,GRAMAJE) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
                ps.setInt(1,disco.getId_proveedor());
                ps.setString(2,disco.getCodigo());
                ps.setString(3,disco.getTitulo());
                ps.setString(4,disco.getAutor());
                ps.setInt(5,disco.getAnio_lanzamiento());
                ps.setInt(6,disco.getPrecio_base());
                ps.setString(7,disco.getEstado());
                if(disco instanceof CD) {
                    CD cd = (CD) disco;
                    ps.setInt(8,cd.getCantidadDisco());
                    ps.setString(9,cd.getTipoEstuche());
                    ps.setNull(10,Types.INTEGER);
                    ps.setNull(11,Types.INTEGER);
                    ps.setNull(12,Types.INTEGER);
                }else if(disco instanceof Vinilo) {
                    Vinilo vinilo = (Vinilo) disco;
                    ps.setNull(8,Types.INTEGER);
                    ps.setNull(9,Types.VARCHAR);
                    ps.setInt(10,vinilo.getTamanioPulgadas());
                    ps.setInt(11,vinilo.getVelocidadRpm());
                    ps.setInt(12,vinilo.getGramaje());
                }
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException(e.getMessage(), e);
        }
    }



    @Override
    public void actualizar(Disco disco) {

        String sql = "UPDATE disco SET ID_PROVEEDOR=?,CODIGO=?,TITULO=?,AUTOR=?,ANIO_LANZAMIENTO=?,PRECIO_BASE=?,ESTADO=?,CANTIDAD_DISCOS=?,TIPO_ESTUCHE=?,TAMANIO_PULGADA=?,VELOCIDAD_REPRODUCCION=?,GRAMAJE=? WHERE CODIGO =?";

        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,disco.getId_proveedor());
            ps.setString(2,disco.getCodigo());
            ps.setString(3,disco.getTitulo());
            ps.setString(4,disco.getAutor());
            ps.setInt(5,disco.getAnio_lanzamiento());
            ps.setInt(6,disco.getPrecio_base());
            ps.setString(7,disco.getEstado());
            if(disco instanceof CD) {
                CD cd = (CD) disco;
                ps.setInt(8,cd.getCantidadDisco());
                ps.setString(9,cd.getTipoEstuche());
                ps.setNull(10,Types.INTEGER);
                ps.setNull(11,Types.INTEGER);
                ps.setNull(12,Types.INTEGER);
            }else if(disco instanceof Vinilo) {
                Vinilo vinilo = (Vinilo) disco;
                ps.setNull(8,Types.INTEGER);
                ps.setNull(9,Types.VARCHAR);
                ps.setInt(10,vinilo.getTamanioPulgadas());
                ps.setInt(11,vinilo.getVelocidadRpm());
                ps.setInt(12,vinilo.getGramaje());
            }
            ps.setString(13,disco.getCodigo());
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException(e.getMessage(), e);
        }

    }

    @Override
    public void eliminar(String codigo) {
        String sql = "DELETE FROM disco WHERE CODIGO =?";
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps =con.prepareStatement(sql)){
            ps.setString(1,codigo);
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException(e.getMessage(), e);
        }
    }
}
