package com.example.DAWI_T2_ALBURQUEQUE_API.controllers;

import com.example.DAWI_T2_ALBURQUEQUE_API.models.Proveedores;
import com.example.DAWI_T2_ALBURQUEQUE_API.services.interfaces.ProveedoresInterfaces;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/proveedores")
@RequiredArgsConstructor
public class ProveedoresController {
    private final ProveedoresInterfaces proveedoresInterfaces;

    @GetMapping("/all")
    public ResponseEntity<List<Proveedores>> listarProveedores() {
        List<Proveedores> lista =  proveedoresInterfaces.listarProveedores();
        return ResponseEntity.ok(lista);
    }
}
