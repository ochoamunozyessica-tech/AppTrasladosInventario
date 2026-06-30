package com.traslados.vista;

import com.traslados.dao.ProductoDAO;
import com.traslados.modelo.Producto;

public class Principal {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        Producto p = new Producto();

        p.setNombre("Arroz");
        p.setCantidad(100);
        p.setUbicacion("Bodega Central");

        dao.insertarProducto(p);

        dao.listarProductos();
    }

    public Principal() {
    }
}