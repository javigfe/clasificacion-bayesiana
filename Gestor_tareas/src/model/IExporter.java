package model;

import java.util.HashMap;

public interface IExporter {

    public HashMap<Integer,Task> importarTareas() throws ExporterException;
    public boolean exportarTareas(HashMap<Integer,Task> tareas) throws ExporterException;
}
