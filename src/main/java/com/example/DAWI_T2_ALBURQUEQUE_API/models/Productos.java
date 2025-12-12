package com.example.DAWI_T2_ALBURQUEQUE_API.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table
@Entity(name = "productos")
public class Productos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre_producto;
    private Integer cantidad;
    private Double precio_unitario;

    @ManyToOne
    @JoinColumn(name = "proveedor_id", insertable = false, updatable = false)
    @JsonIgnore
    private Proveedores proveedor;

    @Column(name = "proveedor_id")
    private Long proveedorId;
}
