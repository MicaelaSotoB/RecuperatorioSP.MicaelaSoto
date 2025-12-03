/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 *
 * @author Moony
 */
public abstract class ProductoLimpieza {
    protected String nombreComercial;
    protected String concentracion;
    protected String fechaVencimiento;
    protected String tipo;
    private transient LocalDate fechaVencimientoFormateada;

    public ProductoLimpieza(String nombreComercial, String concentracion, String fechaVencimiento) {
        this.nombreComercial = nombreComercial;
        this.concentracion = concentracion;
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getNombreComercial() {
        return this.nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getConcentracion() {
        return this.concentracion;
    }

    public void setConcentracion(String concentracion) {
        this.concentracion = concentracion;
    }

    public String getFechaVencimiento() {
        return this.fechaVencimiento;
    }
    
    public boolean venceEn60Dias() {
        LocalDate hoy = LocalDate.now();
        LocalDate limite = hoy.plusDays(60);

        LocalDate vencimiento = getFechaVencimientoFormateada();

        return !vencimiento.isBefore(hoy) && !vencimiento.isAfter(limite);
    }
    
    public LocalDate getFechaVencimientoFormateada(){
        if (fechaVencimientoFormateada == null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");
            fechaVencimientoFormateada = LocalDate.parse(fechaVencimiento, formatter);
        }
        return fechaVencimientoFormateada;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + Objects.hashCode(this.nombreComercial);
        hash = 89 * hash + Objects.hashCode(this.concentracion);
        hash = 89 * hash + Objects.hashCode(this.fechaVencimiento);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ProductoLimpieza other = (ProductoLimpieza) obj;
        if (!Objects.equals(this.nombreComercial, other.nombreComercial)) {
            return false;
        }
        if (!Objects.equals(this.concentracion, other.concentracion)) {
            return false;
        }
        return Objects.equals(this.fechaVencimiento, other.fechaVencimiento);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("nombreComercial: ").append(nombreComercial);
        sb.append(", concentracion: ").append(concentracion);
        sb.append(", fechaVencimiento: ").append(fechaVencimiento);
        return sb.toString();
    }
    
    
}
