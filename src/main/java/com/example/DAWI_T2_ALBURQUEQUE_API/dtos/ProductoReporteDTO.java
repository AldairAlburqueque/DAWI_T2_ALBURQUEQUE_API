package com.example.DAWI_T2_ALBURQUEQUE_API.dtos;

import lombok.Data;

@Data
public class ProductoReporteDTO {
    private String nombre_producto;
    private Integer cantidad;
    private Double precio_unitario;

    private String nombre_proveedor;
    private String direccion;
    private String apoderado_legal;
}
