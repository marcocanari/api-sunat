package com.codigo.apis_externas.mapper;

import com.codigo.apis_externas.dto.SunatRucResponse;
import com.codigo.apis_externas.model.SunatPerson;

public class SunatMapper {

    public static SunatPerson toEntity(SunatRucResponse dto){
        SunatPerson person= new SunatPerson();

        person.setNumeroDocumento(dto.numero_documento());
        person.setRazonSocial(dto.razon_social());
        person.setEstado(dto.estado());
        person.setCondicion(dto.condicion());
        person.setDireccion(dto.direccion());
        person.setUbigeo(dto.ubigeo());
        //person.setViaTipo(dto.via_tipo());
        //person.setViaNombre(dto.via_nombre());
        //person.setZonaCodigo(dto.zona_codigo());
        //person.setZonaTipo(dto.zona_tipo());
        //person.setNumeroLote(dto.numeroLote());
        //person.setInterior(dto.interior());
        //person.setLote(dto.lote());
        //person.setDpto(dto.dpto());
        //person.setManzana(dto.manzana());
        //person.setKilometro(dto.kilometro());
        person.setDistrito(dto.distrito());
        person.setProvincia(dto.provincia());
        person.setDepartamento(dto.departamento());
        person.setEsAgenteRetencion(dto.es_agente_retencion());
        person.setEsBuenContribuyente(dto.es_buen_contribuyente());
        //person.setLocalesAnexos(dto.locales_anexos());
        return person;
    }
}
