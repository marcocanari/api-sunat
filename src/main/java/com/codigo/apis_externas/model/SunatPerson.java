package com.codigo.apis_externas.model;

import jakarta.persistence.*;

@Entity
@Table(name = "sunat_person")
public class SunatPerson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // longitud RUC
    @Column(nullable = false, length = 11)
    private String numeroDocumento;
    @Column(nullable = false)
    private String razonSocial;
    private String estado;
    private String condicion;
    private String direccion;
    private String ubigeo;
    //private String viaTipo;
    //private String viaNombre;
    //private String zonaCodigo;
    //private String zonaTipo;
    //private String numeroLote; // OJO
    //private String interior;
    //private String lote;
    //private String dpto;
    //private String manzana;
    //private String kilometro;
    private String distrito;
    private String provincia;
    private String departamento;
    private boolean esAgenteRetencion;
    private boolean esBuenContribuyente;
    //private Object localesAnexos;



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public boolean isEsAgenteRetencion() {
        return esAgenteRetencion;
    }

    public void setEsAgenteRetencion(boolean esAgenteRetencion) {
        this.esAgenteRetencion = esAgenteRetencion;
    }

    public boolean isEsBuenContribuyente() {
        return esBuenContribuyente;
    }

    public void setEsBuenContribuyente(boolean esBuenContribuyente) {
        this.esBuenContribuyente = esBuenContribuyente;
    }


    public String getUbigeo() {
        return ubigeo;
    }

    public void setUbigeo(String ubigeo) {
        this.ubigeo = ubigeo;
    }


}
