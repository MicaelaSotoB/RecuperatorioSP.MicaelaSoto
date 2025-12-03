/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import excepciones.CamposVaciosException;
import excepciones.FechaInvalidaException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.ProductoEcologico;
import models.ProductoLimpieza;
import models.ProductoQuimico;

/**
 * FXML Controller class
 *
 * @author Moony
 */
public class FormularioController implements Initializable {
    @FXML
    private ComboBox<String> comboTipoProducto;
    
    @FXML
    private TextField txtNombreComercial;
    
    @FXML
    private TextField txtConcentracion;
    
    @FXML
    private TextField txtFechaVencimiento;
    
    @FXML
    private Label lblCampoAdicional;
    
    @FXML
    private ComboBox<String> comboCampoAdicional;
    
    @FXML
    private Button btnCancelar;
    
    private boolean confirmado;
    
    private ProductoLimpieza productoLimpieza;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        comboTipoProducto.getItems().addAll("Quimico", "Ecologico");
    }    
    
    public ProductoLimpieza getProducto(){
        return this.confirmado ? this.productoLimpieza : null;
    }
    
    public void setProducto(ProductoLimpieza producto){
        this.productoLimpieza = producto;
        if(this.productoLimpieza != null){
            if (this.productoLimpieza instanceof ProductoQuimico productoQuimico) {
                comboTipoProducto.setValue("Quimico");
                this.comboCampoAdicional.setValue(productoQuimico.getAdvertencia());
                
            } else if (this.productoLimpieza instanceof ProductoEcologico productoEcologico) {
                comboTipoProducto.setValue("Ecologico");
              
                this.comboCampoAdicional.setValue(productoEcologico.getEtiquetaBiologica());
            }
            this.comboTipoProducto.setDisable(true);
            this.txtNombreComercial.setText(producto.getNombreComercial());
            this.txtConcentracion.setText(producto.getConcentracion());
            this.txtFechaVencimiento.setText(producto.getFechaVencimiento().toString());
            this.ajustarTipo();
        }
    }
    private void ajustarTipo(){
        String tipo = comboTipoProducto.getValue();
        if (tipo == null) return;
        System.out.println(tipo);
        
        this.comboCampoAdicional.getItems().clear();
        switch (tipo) {
            case "Quimico":
                this.lblCampoAdicional.setText("Advertencia");
                this.comboCampoAdicional.getItems().addAll("Toxico", "Corrosivo", "Inflamable");
                this.lblCampoAdicional.setVisible(true);
                this.comboCampoAdicional.setVisible(true);
                break;
            case "Ecologico":
                this.lblCampoAdicional.setText("Etiqueta biologica:  ");
                this.comboCampoAdicional.getItems().addAll("Biodegradable", "Sin parabenos", "Aprobado por INTA");
                this.lblCampoAdicional.setVisible(true);
                this.comboCampoAdicional.setVisible(true);
                break;
        }
    }
    
    @FXML
    private void aplicarTipo(){
        this.ajustarTipo();
    }
    
    @FXML
    private void aceptar(ActionEvent a){
        String tipo = this.comboTipoProducto.getValue();
        String nombre = this.txtNombreComercial.getText();
        String concentracion = this.txtConcentracion.getText();
        String fechaVencimiento = this.txtFechaVencimiento.getText();
        String campoAdicional = this.comboCampoAdicional.getValue();
        try{
            validarCampos(tipo, nombre, concentracion, fechaVencimiento, campoAdicional);
            
            if(this.productoLimpieza == null){
                switch(tipo){
                    case "Quimico" -> this.productoLimpieza = new ProductoQuimico(nombre, concentracion, fechaVencimiento, campoAdicional);
                    case "Ecologico" -> this.productoLimpieza = new ProductoEcologico(nombre, concentracion, fechaVencimiento, campoAdicional);
                }
            } else {
                this.productoLimpieza.setNombreComercial(nombre);
                this.productoLimpieza.setConcentracion(concentracion);
                this.productoLimpieza.setFechaVencimiento(fechaVencimiento);
                switch(comboTipoProducto.getValue()){
                    case "Quimico" -> ((ProductoQuimico) this.productoLimpieza).setAdvertencia(campoAdicional);
                    case "Ecologico" -> ((ProductoEcologico) this.productoLimpieza).setEtiquetaBiologica(campoAdicional);
                }
            }
            
            this.confirmado = true;
            this.cerrarVentana();
            
        } catch (CamposVaciosException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Campos Vacios");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        } catch (FechaInvalidaException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Fecha de vencimiento incorrecta");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
    
    private void validarCampos(String tipo, String nombreComercial, String concentracion, String fechaVencimiento, String campoAdicional) 
        throws CamposVaciosException, FechaInvalidaException {
        
        if(nombreComercial.isEmpty() || concentracion.isEmpty() || fechaVencimiento.isEmpty() || campoAdicional == null || tipo == null){
            throw new CamposVaciosException("Debes rellenar todos los campos");
        }
        
        if(!esFechaValida(fechaVencimiento)){
            throw new FechaInvalidaException("Debes colocar fecha valida en formato DD/MM/YYYY");
        }
        
       
    }

    
    private boolean esFechaValida(String fecha) {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/uuuu")
        .withResolverStyle(ResolverStyle.STRICT);

        try {
            LocalDate.parse(fecha, f);
            return true;  
        } catch (Exception e) {
            return false; 
        }
    }
    
    
    @FXML
    private void cancelar(ActionEvent a){
        
        this.cerrarVentana();
    }
    
    private void cerrarVentana(){
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }
    
}
