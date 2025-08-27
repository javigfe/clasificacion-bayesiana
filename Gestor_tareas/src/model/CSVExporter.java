package model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CSVExporter implements IExporter {

    Path ruta = Paths.get(System.getProperty("user.home"), "OneDrive","Escritorio", "output.csv");
    String delimitador = "\t";

    @Override
    public HashMap<Integer, Task> importarTareas() throws ExporterException{

        HashMap<Integer, Task> tareas = new HashMap<>();
        try {
            List<String> lineas = Files.readAllLines(ruta);
            for (String linea : lineas) {
                String[] chunks = linea.split(delimitador);
                int identificador = Integer.parseInt(chunks[0]);
                Task tarea = Task.getTareaFromDelimitedString(chunks, delimitador);
                tareas.put(identificador, tarea);
            }
            return tareas;
        } catch (IOException e) {
            return null;
        } catch (NumberFormatException e){
            return null;
        }
    }

    @Override
    public boolean exportarTareas(HashMap<Integer, Task> tareas) throws ExporterException{

        ArrayList<String> lineas = new ArrayList<>();
        for (Map.Entry<Integer, Task> entry : tareas.entrySet()) {
            lineas.add(entry.getKey()+ delimitador + entry.getValue().getDelimitedStringFromTarea(delimitador));
        }
        try {
            Files.write(ruta, lineas, StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            System.err.println("Ocurrió un error al intentar exportar las tareas: " + e.getMessage());
            return false;
        }
    }
}

