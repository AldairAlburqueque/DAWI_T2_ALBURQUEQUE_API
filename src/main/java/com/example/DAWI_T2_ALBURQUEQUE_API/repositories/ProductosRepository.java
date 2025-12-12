package com.example.DAWI_T2_ALBURQUEQUE_API.repositories;

import com.example.DAWI_T2_ALBURQUEQUE_API.models.Productos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductosRepository extends JpaRepository<Productos, Long> {
    List<Productos> findByProveedor_Id(Long proveedorId);
}

