package model;

import java.util.HashMap;

public interface IRepository {

    public void anadirTarea(Task tarea) throws RepositoryException;
    public void eliminarTarea(int identificador) throws RepositoryException;
    public void modificarTarea(int identificador, Task tarea) throws RepositoryException;
    public void cambiarCompletado(int identificador, Task tarea) throws RepositoryException; 
    public HashMap<Integer,Task> getTareas() throws RepositoryException;
    public HashMap<Integer,Task> getTareasSinCompletar() throws RepositoryException;
    public void guardarTareas() throws RepositoryException;
    public void cargarTareasImportadas(HashMap<Integer,Task> tareas) throws RepositoryException;    
}

