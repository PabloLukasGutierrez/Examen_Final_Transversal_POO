package org.example.examen_final_transversal_poo.repositorio;

import org.example.examen_final_transversal_poo.dao.ProveedorSQL;

public class RepositorioProveedores {
    ProveedorSQL proveedorSQL = new ProveedorSQL();

    public String listarProveedor(int id){
            return proveedorSQL.obtenerNombreCompletoPorId(id);
        }

    public int buscarProveedor(String proveedor){
        return proveedorSQL.obtenerIdPorNombreCompleto(proveedor);
    }

    public int cantidadDeProductos(int id_proveedor){
        return proveedorSQL.contarProductosPorProveedor(id_proveedor);
    }
}
