package com.pfbf.msEntregas.controller;

import com.pfbf.msEntregas.service.EntregasServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/entregas")
@RequiredArgsConstructor
public class EntregasController {
    private final EntregasServices entregasServices;
}
