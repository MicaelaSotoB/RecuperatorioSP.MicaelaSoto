/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;
import models.GestorProductoLimpieza;
import models.ProductoLimpieza;

/**
 * FXML Controller class
 *
 * @author Moony
 */
public class ProximosAVencerViewController implements Initializable {

    @FXML
    private ListView<ProductoLimpieza> listViewProximos;
    
    private GestorProductoLimpieza gestor;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }    
    
    public void setGestor(GestorProductoLimpieza gestorProductos){
        this.gestor = gestorProductos;
        this.actualizarListViewProximos();
    }
    
    private void actualizarListViewProximos(){
        this.listViewProximos.getItems().clear();
        this.listViewProximos.getItems().addAll(this.gestor.getListaProductosProximosAVencer());
    }
    
    
}
