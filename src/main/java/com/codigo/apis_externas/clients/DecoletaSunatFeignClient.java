package com.codigo.apis_externas.clients;

import com.codigo.apis_externas.dto.SunatRucResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "decoletaSunatClient", url = "${decoleta.base-url}")
public interface DecoletaSunatFeignClient {
    @GetMapping("/v1/sunat/ruc")    //para completar la URL
    SunatRucResponse consultarRuc(@RequestParam("numero") String numero,
                                  @RequestHeader("Authorization") String authorization);
}
