package com.example.DAWI_T2_ALBURQUEQUE_API.services.implementation;

import com.example.DAWI_T2_ALBURQUEQUE_API.models.Proveedores;
import com.example.DAWI_T2_ALBURQUEQUE_API.repositories.ProveedoresRepository;
import com.example.DAWI_T2_ALBURQUEQUE_API.services.interfaces.ProveedoresInterfaces;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
class ProveedoresService implements ProveedoresInterfaces {
    private final ProveedoresRepository proveedoresRepository;

    @Override
    public List<Proveedores> listarProveedores() {
        return proveedoresRepository.findAll();
    }
}
