package com.clubdeportivo2.servicioreservas.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.clubdeportivo2.servicioreservas.model.dto.Cancha;

@FeignClient(name = "cancha-service", url = "http://localhost:8081")
public interface CanchaClient {

    @GetMapping("/canchas/{id}")
    Cancha obtenerCanchaPorId(Long id);
}
    

