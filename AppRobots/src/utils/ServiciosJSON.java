package utils;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class ServiciosJSON<T> {
    private final Gson gson;
    
    public ServiciosJSON(Gson gson) {
        this.gson = gson;
    }

    public void guardar(String archivo, List<T> lista) {
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            

            for (T item : lista) {

                String json = this.gson.toJson(item);
                
                writer.write(json);
                writer.newLine(); 
            }
            System.out.println("Lista guardada en JSON correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public List<String> cargar(String archivo) {
        List<String> lineas = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
        }
        
        return lineas;
    }
}


