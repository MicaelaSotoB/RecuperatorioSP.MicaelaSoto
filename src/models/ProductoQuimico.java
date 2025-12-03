/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Moony
 */
public class ProductoQuimico extends ProductoLimpieza{
    private String advertencia;
    
    public ProductoQuimico(String nombreComercial, String concentracion, String fechaVencimiento, String advertencia) {
        super(nombreComercial, concentracion, fechaVencimiento);
        this.advertencia = advertencia;
        this.tipo = "Quimico";
    }

    public String getAdvertencia() {
        return advertencia;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ProductoQuimico - ").append(super.toString());
        sb.append(", advertencia:").append(advertencia);
        
        return sb.toString();
    }

    public void setAdvertencia(String advertencia) {
        this.advertencia = advertencia;
    }
    
    
}
