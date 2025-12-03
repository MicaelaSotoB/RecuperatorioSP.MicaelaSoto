/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import excepciones.ProductoExistenteException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.GestorProductoLimpieza;
import models.ProductoLimpieza;

/**
 * FXML Controller class
 *
 * @author Moony
 */
public class ViewController implements Initializable {

    @FXML
    private Button btnAgregar;
    
    @FXML
    private Button btnModificar;
    
    @FXML
    private Button btnEliminar;
    
    @FXML
    private Button btnProximosAVencer;
    
    @FXML
    private ListView<ProductoLimpieza> listViewProducto;
    
    private GestorProductoLimpieza gestor = new GestorProductoLimpieza();

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        gestor.cargarDatos();
        this.actualizarListView();
    }    
    
    
    @FXML
    private void agregar(ActionEvent a){
        this.abrirFormulario(null);
    }
    
    @FXML
    private void verProximosAVencer(ActionEvent a){
        System.out.println(getClass().getResource("/views/proximosAVencerView.fxml"));
         try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/proximosAVencerView.fxml"));
            
            
            Scene scene = new Scene(loader.load());
            
            ProximosAVencerViewController controller = loader.getController();
            
            controller.setGestor(gestor);
            
            Stage stage = new Stage();
            
            stage.initModality(Modality.APPLICATION_MODAL);
            
            stage.setScene(scene);
            
            stage.showAndWait();
        
         } catch (Exception e){
             System.out.println(e.getMessage());
        }
    }
    
    private void abrirFormulario(ProductoLimpieza productoExistente){
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
            
            Scene scene = new Scene(loader.load());
            
            FormularioController controller = loader.getController();
            
            controller.setProducto(productoExistente);
            
            Stage stage = new Stage();
            
            stage.initModality(Modality.APPLICATION_MODAL);
            
            stage.setScene(scene);
            
            stage.showAndWait();
            
            ProductoLimpieza resultado = controller.getProducto();
            
            if(resultado != null){
                if (productoExistente == null){ 
                    try {
                        gestor.agregar(resultado);
                    } catch(ProductoExistenteException e){
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText("Producto ya existe");
                        alert.setContentText(e.getMessage());
                        alert.showAndWait();
                    }
                }
                
                this.actualizarListView();
            }
            
        } catch (Exception e){
            
        }
    }
    
    @FXML
    private void eliminar(ActionEvent a){
        ProductoLimpieza seleccionado = this.listViewProducto.getSelectionModel().getSelectedItem();
        if(seleccionado != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar eliminacion");
            alert.setHeaderText("Quiere eliminar el producto elegido?");
            alert.setContentText(seleccionado.toString());
            Optional<ButtonType> resultado = alert.showAndWait();
            if(resultado.isPresent() && resultado.get() == ButtonType.OK){
                this.gestor.eliminar(seleccionado);
                this.actualizarListView();
            }
        }
    }
    
    private void actualizarListView(){
        this.listViewProducto.getItems().clear();
        this.listViewProducto.getItems().addAll(this.gestor.getListaProducto());
        gestor.guardarDatosProductos();
        gestor.guardarDatosProductosProntoVencimiento();
    }
    
    @FXML
    private void modificar(ActionEvent a){
        ProductoLimpieza seleccionado = this.listViewProducto.getSelectionModel().getSelectedItem();
        if(seleccionado != null) this.abrirFormulario(seleccionado);
    }
}
