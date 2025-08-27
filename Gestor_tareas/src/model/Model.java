package model;

import java.io.File;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class Model {

    private IRepository repository;
    private IExporter exporter;
    private ExporterFactory exporterFactory = new ExporterFactory();
    File ficheroEstadoSerializado;

    public Model(){
    }

    public Model(IRepository repository) {
        this.repository = repository;
        ficheroEstadoSerializado = Paths.get(System.getProperty("user.home"), "Desktop", "model.bin").toFile();
    }

    public void setExporter(String formato) {
        if(exporterFactory.getExporter(formato)!=null){
            this.exporter=exporterFactory.getExporter(formato);
        } else {
            System.out.println("Formato inválido");
        }
    }

    public void setRepository(IRepository repository) {
        this.repository = repository;
    }    


    //Métodos del repositorio
    public void anadirTarea(Task tarea) throws RepositoryException{
        repository.anadirTarea(tarea);
    }

    public void eliminarTarea(int identificador) throws RepositoryException{
        repository.eliminarTarea(identificador);
    }

    public void modificarTarea(int identificador, Task tarea) throws RepositoryException{
        repository.modificarTarea(identificador, tarea);
    }

    public void cambiarCompletado(int identificador, Task tarea) throws RepositoryException{
        repository.cambiarCompletado(identificador, tarea);
    }

    public HashMap<Integer,Task> getTareas() throws RepositoryException{
        return repository.getTareas();
    }

    public HashMap<Integer,Task> getTareasSinCompletar() throws RepositoryException{
        return repository.getTareasSinCompletar();
    }  

    public Task getTareaPorIdentificador(int identificador) throws RepositoryException{
        return repository.getTareas().get(identificador);
    }

    public void guardarTareas() throws RepositoryException{
        repository.guardarTareas();
    }

    //Métodos que dependen del exporter y del repositorio
    public boolean exportarTareas() throws ExporterException,RepositoryException{
        return exporter.exportarTareas(repository.getTareas());
    }

    public void importarTareas() throws ExporterException,RepositoryException{

        HashMap<Integer,Task> tareasImportadas = exporter.importarTareas();
        if(tareasImportadas==null){
            throw new ExporterException();
        }
        HashMap<Integer,Task> tareas = new HashMap<>();
            for (Map.Entry<Integer, Task> entry : tareasImportadas.entrySet()) {
                if (!repository.getTareas().containsKey(entry.getKey())) {
                    tareas.put(entry.getKey(), entry.getValue());
                }
            }
            repository.cargarTareasImportadas(tareas);
    }
}