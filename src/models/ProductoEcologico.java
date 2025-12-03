/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Moony
 */
public class ProductoEcologico extends ProductoLimpieza {
    private String etiquetaBiologica;

    public ProductoEcologico(String nombreComercial, String concentracion, String fechaVencimiento, String etiquetaBiologica) {
        super(nombreComercial, concentracion, fechaVencimiento);
        this.etiquetaBiologica = etiquetaBiologica;
        this.tipo = "Ecologico";
    }

    public String getEtiquetaBiologica() {
        return etiquetaBiologica;
    }

    public void setEtiquetaBiologica(String etiquetaBiologica) {
        this.etiquetaBiologica = etiquetaBiologica;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ProductoEcologico - ").append(super.toString());
        sb.append(", Etiqueta biologica:").append(this.etiquetaBiologica);
        
        return sb.toString();
    }
    
    
    
}
