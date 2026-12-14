package org.example.examen_final_transversal_poo.dao;

import org.example.examen_final_transversal_poo.conexionBD.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProveedorSQL {
    public String obtenerNombreCompletoPorId(int idProveedor) {

        String sql = "SELECT PRIMER_NOMBRE,PRIMER_APELLIDO FROM PROVEEDOR WHERE ID_PROVEEDOR = ?";
        try(Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProveedor);


            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                String nombre = rs.getString("PRIMER_NOMBRE");
                String apellido = rs.getString("PRIMER_APELLIDO");
                return nombre + " " + apellido;}
            }

        }catch (SQLException e){
            throw new PersistenciaException("Error al cargar a un proveedor", e);
        }
        return "Proveedor no encontrado";
    }

    public int obtenerIdPorNombreCompleto(String nombreCompleto) {

        String[] partes = nombreCompleto.split(" ", 2);
        String nombre = partes[0];
        String apellido = partes[1];

        String sql = "SELECT ID_PROVEEDOR FROM proveedor WHERE PRIMER_NOMBRE = ? AND PRIMER_APELLIDO = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, apellido);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_proveedor");
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar el ID del proveedor",e );
        }
        return 0;
    }

    public int contarProductosPorProveedor(int idProveedor)  {
        String sql = "SELECT COUNT(*) AS total FROM DISCO WHERE ID_PROVEEDOR = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idProveedor);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al contar productos del proveedor: " + e);
        }
        return 0;
    }
}