package com.codigo.apis_externas.dto;

public record SunatRucResponse(
         String razon_social,
         String numero_documento,
         String estado,
         String condicion,
         String direccion,
         String ubigeo,
         //String via_tipo,
         //String via_nombre,
         //String zona_codigo,
         //String zona_tipo,
         //String numeroLote,
         //String interior,
         //String lote,
         //String dpto,
         //String manzana,
         //String kilometro,
         String distrito,
         String provincia,
         String departamento,
         boolean es_agente_retencion,
         boolean es_buen_contribuyente
         //Object locales_anexos
) {
    // servira para almacenar o recibir la respuesta del API - del servicio que se va a consultar

}
