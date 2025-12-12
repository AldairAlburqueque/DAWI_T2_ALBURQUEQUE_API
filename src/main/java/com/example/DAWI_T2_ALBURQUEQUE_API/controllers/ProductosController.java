package com.example.DAWI_T2_ALBURQUEQUE_API.controllers;

import com.example.DAWI_T2_ALBURQUEQUE_API.dtos.ProductoReporteDTO;
import com.example.DAWI_T2_ALBURQUEQUE_API.models.Productos;
import com.example.DAWI_T2_ALBURQUEQUE_API.services.interfaces.ProductosInterfaces;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductosController {
    private final ProductosInterfaces productosInterfaces;

    @GetMapping("/all")
    public ResponseEntity<List<Productos>> listarProductos() {
        List<Productos> lista = productosInterfaces.listarProductos();
        return ResponseEntity.ok(lista);
    }

    @PostMapping("/save")
    public ResponseEntity<Productos> agregarProducto(@RequestBody Productos producto){
        Productos creado = productosInterfaces.agregarProductos(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productosInterfaces.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/proveedor/{id}")
    public ResponseEntity<List<ProductoReporteDTO>> listarPorProveedor(@PathVariable Long id) {
        List<ProductoReporteDTO> lista = productosInterfaces.listarProductosPorProveedor(id);
        return ResponseEntity.ok(lista);
    }
}
