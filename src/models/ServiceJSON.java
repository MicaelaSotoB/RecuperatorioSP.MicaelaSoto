/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import utilidades.SerializableJSON;

/**
 *
 * @author Moony
 */
public class ServiceJSON implements SerializableJSON<ProductoLimpieza> {
    private final Gson gson;


    public ServiceJSON() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    @Override
    public List<ProductoLimpieza> cargar(String archivo) {
        List<ProductoLimpieza> productos = new ArrayList<>();

        try (Reader reader = new FileReader(archivo)) {
            JsonArray array = JsonParser.parseReader(reader).getAsJsonArray();

            for (JsonElement elem : array) {
                JsonObject obj = elem.getAsJsonObject();
                String tipo = obj.get("tipo").getAsString();

                switch (tipo) {
                    case "Quimico" -> productos.add(gson.fromJson(obj, ProductoQuimico.class));
                    case "Ecologico" -> productos.add(gson.fromJson(obj, ProductoEcologico.class));
                }
            }

        } catch (Exception e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }

        return productos;
    }

    @Override
    public void guardar(String archivo, List<ProductoLimpieza> lista) {
        try (Writer writer = new FileWriter(archivo)) {
            gson.toJson(lista, writer);
        } catch (Exception e) {
            System.out.println("Error al guardar JSON: " + e.getMessage());
        }
    }
    
}

