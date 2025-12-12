package com.example.DAWI_T2_ALBURQUEQUE_API.services.interfaces;

import com.example.DAWI_T2_ALBURQUEQUE_API.dtos.ProductoReporteDTO;
import com.example.DAWI_T2_ALBURQUEQUE_API.models.Productos;

import java.util.List;

public interface ProductosInterfaces {

    List<Productos> listarProductos();
    Productos agregarProductos(Productos productos);
    void eliminarProducto(Long id);
    List<ProductoReporteDTO> listarProductosPorProveedor(Long proveedorId);
}
