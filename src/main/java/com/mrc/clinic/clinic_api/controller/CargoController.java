package com.mrc.clinic.clinic_api.controller;

import com.mrc.clinic.clinic_api.entity.dto.CargoDTO;
import com.mrc.clinic.clinic_api.entity.enums.EnumSituacao;
import com.mrc.clinic.clinic_api.service.CargoService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/cargos")
public class CargoController {

    @Autowired
    private CargoService service;

    @GetMapping
    public ResponseEntity<List<CargoDTO>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @PostMapping
    public ResponseEntity<CargoDTO> save(@RequestBody CargoDTO dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<CargoDTO>> filter(@PathParam("descricao") String descricao, @PathParam("situacao") EnumSituacao situacao) {
        return ResponseEntity.ok(service.filter(descricao, situacao));
    }
}

