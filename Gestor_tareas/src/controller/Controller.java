package controller;

import view.*;
import model.*;


import java.time.LocalDate;
import java.util.HashMap;


public class Controller {
    
    private Model model;
    private SwingView view;

    public Controller(Model model, SwingView swingView){
        this.model = model;
        this.view = swingView;
        this.view.setController(this);
    }

    public void setRepoBin() throws RepositoryException {
        model.setRepository(new BinaryRepository());
        view.setVisible(false);
        new InteractiveView(this).setVisible(true);
    }
    
    public void setRepoNotion() {
        String apiKey = view.getApiKey();
        String dbId = view.getDbId();
        model.setRepository(new NotionRepository(apiKey, dbId));
        view.setVisible(false);
        new InteractiveView(this).setVisible(true);
    }

    public void salir() {
        try {
            model.guardarTareas();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public SwingView getView() {
        return view;
    }
    

    

    public void mostrarMenu() throws RepositoryException,ExporterException{
        this.view.setVisible(true);
    }

    //Métodos que dependen del repositorio
    public void anadirTarea(Task tarea) throws RepositoryException{
        model.anadirTarea(tarea);
    }

    public void eliminarTarea(int identificador) throws RepositoryException {
        model.eliminarTarea(identificador);

    }

    public void cambiarCompletado(int identificador, Task tarea) throws RepositoryException{
        model.cambiarCompletado(identificador, tarea);
    }

    public void modificarTarea(int identificador, Task tarea) throws RepositoryException{
        model.modificarTarea(identificador, tarea);      
    }

    public HashMap<Integer,Task> getTareas() throws RepositoryException {
        return model.getTareas();
    }

    public HashMap<Integer,Task> getTareasSinCompletar() throws RepositoryException {
        return model.getTareasSinCompletar();
    }

    public Task getTareaPorIdentificador(int identificador) throws RepositoryException{
        return model.getTareaPorIdentificador(identificador);
    }

    public void guardarTareas() throws RepositoryException {
        model.guardarTareas();
    }

    
    //Exportador
    public void importarTareas() throws ExporterException, RepositoryException{
        model.importarTareas();
    }

    public void exportarTareas() throws ExporterException, RepositoryException{
        model.exportarTareas();
    }

    public void setExporter(String formato){
        model.setExporter(formato);
    }


    //Métodos auxiliares
    public boolean isCompleted(Task tarea){
        return tarea.isCompleted();
    }

    public String getContrario(Task tarea) {
        if(tarea.isCompleted()){
            return "NO COMPLETADO";
        } else {
            return "COMPLETADO";
        }
    }

    public String getCompletado(Task tarea) {
        if(!tarea.isCompleted()){
            return "NO COMPLETADO";
        } else {
            return "COMPLETADO";
        }
    }

    public Task guardarEleccion(HashMap<Integer,Task> tareas, int eleccion) {
            return tareas.get(eleccion);    
    }

    public LocalDate getDateFromString(String string) throws Exception{
        return Task.getDateFromString(string);      
    }

    public String getTareaAsString(Task tarea) {
        return tarea.getAsRowString();
    }
}



