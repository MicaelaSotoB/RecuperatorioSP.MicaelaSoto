/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import excepciones.ProductoExistenteException;
import java.io.File;
import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author Moony
 */
public class GestorProductoLimpieza {
    private List<ProductoLimpieza> listaProductos;
    private ServiceJSON servicio;
  
    private final String archivo = "productos.json";
    private final String archivoProximos = "productosProximosAVencer.json";

    public GestorProductoLimpieza() {
        this.listaProductos = new ArrayList<>();
        this.servicio = new ServiceJSON();
        
    }  
    
    public void cargarDatos() {
        if(new File(archivo).exists()){
            this.listaProductos = servicio.cargar(archivo);
        }
    }

    public void guardarDatosProductos() {
        servicio.guardar(archivo, this.listaProductos);
    }
    
    public void guardarDatosProductosProntoVencimiento(){
        servicio.guardar(archivoProximos, this.getListaProductosProximosAVencer());
    }
    
    public void agregar(ProductoLimpieza producto) throws ProductoExistenteException{
        if(listaProductos.contains(producto)){
            throw new ProductoExistenteException("Ya existe este producto");
        }
        listaProductos.add(producto);
    }

    public void eliminar(ProductoLimpieza producto){
        listaProductos.remove(producto);
    }
    
    public List<ProductoLimpieza> getListaProducto() {
        return listaProductos;
    }
    
    public List<ProductoLimpieza> getListaProductosProximosAVencer(){
        List<ProductoLimpieza> productosProximos = new ArrayList<>();
        for(ProductoLimpieza producto : this.listaProductos){
            if(producto.venceEn60Dias()){
               
                productosProximos.add(producto);
            }
        }

        return productosProximos;
    }
    

    
}

