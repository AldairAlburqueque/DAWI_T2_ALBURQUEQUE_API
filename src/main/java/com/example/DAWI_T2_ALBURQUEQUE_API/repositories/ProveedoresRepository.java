package com.example.DAWI_T2_ALBURQUEQUE_API.repositories;

import com.example.DAWI_T2_ALBURQUEQUE_API.models.Proveedores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProveedoresRepository extends JpaRepository<Proveedores, Long> {
}
