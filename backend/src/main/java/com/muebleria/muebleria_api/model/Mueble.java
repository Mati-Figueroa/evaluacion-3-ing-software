package com.muebleria.muebleria_api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "muebles") 
public class Mueble {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long idMueble;

    @Column(nullable = false) 
    private String nombreMueble;

    private String tipo;
    
    @Column(nullable = false)
    private double precioBase;
    
    @Column(nullable = false)
    private int stock;

    @Enumerated(EnumType.STRING) 
    @Column(nullable = false)
    private EstadoMueble estado;

    @Enumerated(EnumType.STRING) 
    @Column(nullable = false)
    private TamañoMueble tamanio; 

    private String material;

   
    public Mueble() {
    }

    public Mueble(String nombreMueble, String tipo, double precioBase, int stock, EstadoMueble estado, TamañoMueble tamanio, String material) {
        this.nombreMueble = nombreMueble;
        this.tipo = tipo;
        this.precioBase = precioBase;
        this.stock = stock;
        this.estado = estado;
        this.tamanio = tamanio;
        this.material = material;
    }

    public Long getIdMueble() {
        return idMueble;
    }

    public void setIdMueble(Long idMueble) {
        this.idMueble = idMueble;
    }

    public String getNombreMueble() {
        return nombreMueble;
    }

    public void setNombreMueble(String nombreMueble) {
        this.nombreMueble = nombreMueble;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public EstadoMueble getEstado() {
        return estado;
    }

    public void setEstado(EstadoMueble estado) {
        this.estado = estado;
    }

    public TamañoMueble getTamanio() {
        return tamanio;
    }

    public void setTamanio(TamañoMueble tamanio) {
        this.tamanio = tamanio;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}