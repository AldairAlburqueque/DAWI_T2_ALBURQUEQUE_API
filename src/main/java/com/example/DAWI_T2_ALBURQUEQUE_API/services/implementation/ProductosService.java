package com.example.DAWI_T2_ALBURQUEQUE_API.services.implementation;

import com.example.DAWI_T2_ALBURQUEQUE_API.dtos.ProductoReporteDTO;
import com.example.DAWI_T2_ALBURQUEQUE_API.models.Productos;
import com.example.DAWI_T2_ALBURQUEQUE_API.repositories.ProductosRepository;
import com.example.DAWI_T2_ALBURQUEQUE_API.services.interfaces.ProductosInterfaces;
import com.example.DAWI_T2_ALBURQUEQUE_API.services.interfaces.ProveedoresInterfaces;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductosService implements ProductosInterfaces {
    private final ProductosRepository productosRepository;
    private final ProveedoresInterfaces proveedoresInterfaces;

    @Override
    public List<Productos> listarProductos() {
        return  productosRepository.findAll();
    }

    @Override
    public Productos agregarProductos(Productos productos) {
        return productosRepository.save(productos);
    }

    @Override
    public void eliminarProducto(Long id) {
        productosRepository.deleteById(id);
    }

    @Override
    public List<ProductoReporteDTO> listarProductosPorProveedor(Long proveedorId) {
        List<Productos> productos = productosRepository.findByProveedor_Id(proveedorId);

        List<ProductoReporteDTO> reporte = new ArrayList<>();

        for (Productos p : productos) {
            ProductoReporteDTO dto = new ProductoReporteDTO();

            dto.setNombre_producto(p.getNombre_producto());
            dto.setCantidad(p.getCantidad());
            dto.setPrecio_unitario(p.getPrecio_unitario());

            dto.setNombre_proveedor(p.getProveedor().getNombre_proveedor());
            dto.setDireccion(p.getProveedor().getDireccion());
            dto.setApoderado_legal(p.getProveedor().getApoderado_legal());

            reporte.add(dto);
        }

        return reporte;
    }
}
