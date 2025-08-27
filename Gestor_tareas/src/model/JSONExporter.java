package model;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Scanner;
import java.nio.file.Paths;
import java.nio.file.Path;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.lang.reflect.Type;
import com.google.gson.reflect.TypeToken;

public class JSONExporter implements IExporter {

    private static final String RUTA = System.getProperty("user.home") + File.separator + "OneDrive" +File.separator +"Escritorio" + File.separator + "output.json";
    private static final File FILE_REF = new File(RUTA);
    
    private static final Path path = Paths.get(System.getProperty("user.home"),"OneDrive","Escritorio","output.json");


    

    @Override
    public HashMap<Integer, Task> importarTareas() throws ExporterException{
        Gson gson = new GsonBuilder()
        .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
        .create();
        try (Scanner scannerRef = new Scanner(FILE_REF)) {
            StringBuilder json = new StringBuilder();
            while (scannerRef.hasNext()) {
                json.append(scannerRef.nextLine());
            }
            Type type = new TypeToken<HashMap<Integer, Task>>(){}.getType();
            HashMap<Integer, Task> myMap = gson.fromJson(json.toString(), type);
            return myMap;
        } catch (IOException e) {
        e.printStackTrace();
        return null;
        }

    }

    @Override
    public boolean exportarTareas(HashMap<Integer, Task> tareas) throws ExporterException{

        Gson gson = new GsonBuilder()
        .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
        .create();
        String json = gson.toJson(tareas);
        try {
            Files.write(path, json.getBytes(StandardCharsets.UTF_8));
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}

