package com.codigo.apis_externas.service;

import com.codigo.apis_externas.clients.DecoletaSunatFeignClient;
import com.codigo.apis_externas.dto.SunatRucResponse;
import com.codigo.apis_externas.mapper.SunatMapper;
import com.codigo.apis_externas.model.SunatPerson;
import com.codigo.apis_externas.repository.SunatPersonRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SunatFeignService {

    private final DecoletaSunatFeignClient feignClient;

    private final SunatPersonRepository personRepository;

    @Value("${decoleta.token}")
    private String token;


    public SunatFeignService(DecoletaSunatFeignClient feignClient, SunatPersonRepository personRepository) {
        this.feignClient = feignClient;
        this.personRepository = personRepository;
    }

    @Transactional
    public SunatPerson consultarGuardar(String ruc){
        return personRepository.findByNumeroDocumento(ruc)
                .orElseGet(() -> {
                    String autho = "Bearer"+token;
                    SunatRucResponse dto = feignClient.consultarRuc(ruc, autho);
                    SunatPerson entity = SunatMapper.toEntity(dto);
                    return personRepository.save(entity);
                });
    }

}
