/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package utilidades;

import java.util.List;

/**
 *
 * @author Moony
 */
public interface SerializableJSON<T>{
    List<T> cargar(String archivo);
    void guardar(String archivo, List<T> lista);
}
