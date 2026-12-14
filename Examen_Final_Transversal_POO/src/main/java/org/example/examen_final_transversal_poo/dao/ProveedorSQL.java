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
}