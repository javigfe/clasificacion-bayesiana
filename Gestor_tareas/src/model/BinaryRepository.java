package model;

import java.io.File;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class BinaryRepository implements IRepository {
   
    private final String carpeta = "tasks.bin";
    private HashMap<Integer,Task> tareas;


    public BinaryRepository() throws RepositoryException {
        tareas = cargarTareas();
    }

    @Override
    public void anadirTarea(Task tarea) throws RepositoryException{
        Random random = new Random();
        int identificador = random.nextInt(1,1000);
        while(getTareas().containsKey(identificador)) {
            identificador = random.nextInt(1000);
        }
        tareas.put(identificador,tarea);
    }

    @Override
    public void eliminarTarea(int identificador) throws RepositoryException {
        tareas.remove(identificador);
    }

    @Override
    public void cambiarCompletado(int identificador, Task tarea) throws RepositoryException{
        if(tareas.get(identificador).isCompleted()==false){
        tareas.get(identificador).setCompleted(true);
        }else{
            tareas.get(identificador).setCompleted(false);
        }
    }

    @Override
    public void modificarTarea(int identificador, Task tarea) throws RepositoryException{
        tareas.put(identificador, tarea);       
    }

    @Override
    public HashMap<Integer,Task> getTareas() throws RepositoryException {
        return new HashMap<>(this.tareas);
    }

    @Override
    public HashMap<Integer,Task> getTareasSinCompletar() throws RepositoryException {
        HashMap<Integer,Task> tareasSinCompletar = new HashMap<>(tareas);
        for (Map.Entry<Integer, Task> entry : tareas.entrySet()) {
            Task value = entry.getValue();
            if(value.isCompleted()){
                tareasSinCompletar.remove(entry.getKey());
            }
        }
        return tareasSinCompletar;
    }

    @Override
    public void cargarTareasImportadas(HashMap<Integer,Task> tasks) throws RepositoryException{
        for (Map.Entry<Integer, Task> entry : tasks.entrySet()) {
            this.tareas.put(entry.getKey(), entry.getValue());
        }
    }


    @Override
    public void guardarTareas() throws RepositoryException{
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(carpeta));
            oos.writeObject(tareas);
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public HashMap<Integer, Task> cargarTareas() throws RepositoryException {
        try {
            File file = new File(carpeta); // carpeta es tu ruta "tasks.bin"
            if (!file.exists()) {
                file.createNewFile(); 
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file));
                oos.writeObject(new HashMap<Integer, Task>());
                oos.close();
            }
    
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
            HashMap<Integer, Task> tareas = (HashMap<Integer, Task>) ois.readObject();
            ois.close();
            return tareas;
        } catch (EOFException e) {
            return new HashMap<>();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }
    
}


