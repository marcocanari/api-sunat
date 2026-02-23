package com.codigo.apis_externas.controller;


import com.codigo.apis_externas.model.SunatPerson;
import com.codigo.apis_externas.service.SunatFeignService;
import jakarta.validation.constraints.Pattern;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sunat")
public class SunatController {

    private final SunatFeignService sunatFeignService;

    public SunatController(SunatFeignService sunatFeignService){
        this.sunatFeignService = sunatFeignService;
    }

    @GetMapping("/feign/{ruc}")
    public SunatPerson feign(@PathVariable @Pattern(regexp = "\\d{11}") String ruc){
        return sunatFeignService.consultarGuardar(ruc);
    }
}
